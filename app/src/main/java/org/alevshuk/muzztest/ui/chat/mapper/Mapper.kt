package org.alevshuk.muzztest.ui.chat.mapper

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.ui.chat.model.ChatItemUi
import org.alevshuk.muzztest.ui.chat.model.MessageType
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.alevshuk.muzztest.ui.chat.model.TimeHeaderUi
import java.time.Duration
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val SectionGap = Duration.ofHours(1)
private val GroupingGap = Duration.ofSeconds(20)

/**
 * Maps messages sorted newest first to chat list items for a reversed list.
 * A [TimeHeaderUi] is placed above the first message and above any message sent more than an hour after the previous one.
 * A message is grouped with the next one (smaller spacing) if the same author sent the next one within 20 seconds.
 */
fun List<Message>.toUi(
    zone: ZoneId = ZoneId.systemDefault(),
    locale: Locale = Locale.getDefault()
): ImmutableList<ChatItemUi> {
    val dayFormatter = DateTimeFormatter.ofPattern("EEEE", locale).withZone(zone)
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm", locale).withZone(zone)

    return flatMapIndexed { index, message ->
        val next = getOrNull(index - 1)
        val previous = getOrNull(index + 1)
        listOfNotNull(
            message.toMessageUi(
                isGroupedWithNext = next != null && next.author == message.author && gap(message, next) < GroupingGap
            ),
            if (previous == null || gap(previous, message) > SectionGap) {
                TimeHeaderUi(
                    messageId = message.id,
                    day = dayFormatter.format(message.sentAt),
                    time = timeFormatter.format(message.sentAt)
                )
            } else {
                null
            }
        )
    }.toImmutableList()
}

private fun gap(
    from: Message,
    to: Message
): Duration = Duration.between(from.sentAt, to.sentAt)

private fun Message.toMessageUi(
    isGroupedWithNext: Boolean
) = MessageUi(
    id = id,
    text = text,
    type = when (author) {
        Author.Me -> MessageType.Outgoing
        Author.Companion -> MessageType.Incoming
    },
    isRead = isRead,
    isGroupedWithNext = isGroupedWithNext
)

package org.alevshuk.muzztest.ui.chat.mock

import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import java.time.Duration
import java.time.Instant

fun mockMessages(now: Instant = Instant.now()): List<Message> {
    val start = now.minus(Duration.ofDays(3))
    val conversation = start.plus(Duration.ofHours(2))
    return listOf(
        Message(1, "Wowsa sounds fun", Author.Companion, start, isRead = true),
        Message(2, "Yeh for sure that works. What time do you think?", Author.Companion, conversation, isRead = true),
        Message(3, "Does 7pm work for you? I've got to go pick up my little brother first from a party", Author.Me, conversation.plusSeconds(60), isRead = true),
        Message(4, "Ok cool!", Author.Companion, conversation.plusSeconds(120), isRead = true),
        Message(5, "What are you up to today?", Author.Me, conversation.plusSeconds(150), isRead = true),
        Message(6, "Nothing much", Author.Companion, conversation.plusSeconds(210), isRead = true),
        Message(7, "Actually just about to go shopping, got any recommendations for a good shoe shop? I'm a fashion disaster", Author.Companion, conversation.plusSeconds(215), isRead = true),
        Message(8, "The last one went on for hours", Author.Companion, conversation.plusSeconds(225), isRead = true),
        Message(9, "Hey, Sara looks great", Author.Me, now.minus(Duration.ofMinutes(5)), isRead = false),
    ).asReversed()
}

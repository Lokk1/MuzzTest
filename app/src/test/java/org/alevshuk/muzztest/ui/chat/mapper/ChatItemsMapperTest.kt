package org.alevshuk.muzztest.ui.chat.mapper

import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.ui.chat.model.ChatItemUi
import org.alevshuk.muzztest.ui.chat.model.MessageType
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.alevshuk.muzztest.ui.chat.model.TimeHeaderUi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Duration
import java.time.Instant
import java.time.ZoneOffset
import java.util.Locale

class ChatItemsMapperTest {

    private val start = Instant.parse("2026-12-10T11:59:00Z")

    private fun message(id: Long, author: Author, after: Duration) = Message(
        id = id,
        text = "message $id",
        author = author,
        sentAt = start.plus(after),
        isRead = false
    )

    private fun List<Message>.toItems(): List<ChatItemUi> = toChatItems(ZoneOffset.UTC, Locale.US)

    private fun List<ChatItemUi>.messages() = filterIsInstance<MessageUi>()

    private fun List<ChatItemUi>.headers() = filterIsInstance<TimeHeaderUi>()

    @Test
    fun `first message is preceded by formatted header`() {
        val items = listOf(message(1, Author.Me, Duration.ZERO)).toItems()

        assertEquals(TimeHeaderUi(messageId = 1, day = "Thursday", time = "11:59"), items.first())
        assertTrue(items[1] is MessageUi)
    }

    @Test
    fun `gap of exactly one hour does not start new section`() {
        val items = listOf(
            message(1, Author.Me, Duration.ZERO),
            message(2, Author.Me, Duration.ofHours(1))
        ).toItems()

        assertEquals(listOf(1L), items.headers().map { it.messageId })
    }

    @Test
    fun `gap over one hour starts new section`() {
        val items = listOf(
            message(1, Author.Me, Duration.ZERO),
            message(2, Author.Companion, Duration.ofHours(1).plusSeconds(1))
        ).toItems()

        assertEquals(listOf(1L, 2L), items.headers().map { it.messageId })
        assertEquals(TimeHeaderUi(messageId = 2, day = "Thursday", time = "12:59"), items[2])
    }

    @Test
    fun `same author within 20 seconds is grouped`() {
        val items = listOf(
            message(1, Author.Companion, Duration.ZERO),
            message(2, Author.Companion, Duration.ofSeconds(19))
        ).toItems()

        assertEquals(listOf(true, false), items.messages().map { it.isGroupedWithNext })
    }

    @Test
    fun `same author after 20 seconds is not grouped`() {
        val items = listOf(
            message(1, Author.Companion, Duration.ZERO),
            message(2, Author.Companion, Duration.ofSeconds(20))
        ).toItems()

        assertFalse(items.messages().first().isGroupedWithNext)
    }

    @Test
    fun `different author within 20 seconds is not grouped`() {
        val items = listOf(
            message(1, Author.Me, Duration.ZERO),
            message(2, Author.Companion, Duration.ofSeconds(5))
        ).toItems()

        assertFalse(items.messages().first().isGroupedWithNext)
    }

    @Test
    fun `author is mapped to message type`() {
        val items = listOf(
            message(1, Author.Me, Duration.ZERO),
            message(2, Author.Companion, Duration.ofSeconds(30))
        ).toItems()

        assertEquals(listOf(MessageType.Outgoing, MessageType.Incoming), items.messages().map { it.type })
    }
}

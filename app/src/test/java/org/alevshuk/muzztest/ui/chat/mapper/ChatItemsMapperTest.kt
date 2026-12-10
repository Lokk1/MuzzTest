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

    private fun List<Message>.toItems(): List<ChatItemUi> = toUi(ZoneOffset.UTC, Locale.US)

    private fun List<ChatItemUi>.messages() = filterIsInstance<MessageUi>()

    private fun List<ChatItemUi>.headers() = filterIsInstance<TimeHeaderUi>()

    @Test
    fun `first message is preceded by formatted header`() {
        val items = listOf(message(1, Author.Me, Duration.ZERO)).toItems()

        assertTrue(items.first() is MessageUi)
        assertEquals(TimeHeaderUi(messageId = 1, day = "Thursday", time = "11:59"), items.last())
    }

    @Test
    fun `empty list maps to no items`() {
        assertTrue(emptyList<Message>().toItems().isEmpty())
    }

    @Test
    fun `new section on next day shows its own day name`() {
        val items = listOf(
            message(2, Author.Me, Duration.ofDays(1)),
            message(1, Author.Me, Duration.ZERO)
        ).toItems()

        assertEquals(listOf("Friday", "Thursday"), items.headers().map { it.day })
    }

    @Test
    fun `gap of exactly one hour does not start new section`() {
        val items = listOf(
            message(2, Author.Me, Duration.ofHours(1)),
            message(1, Author.Me, Duration.ZERO)
        ).toItems()

        assertEquals(listOf(1L), items.headers().map { it.messageId })
    }

    @Test
    fun `gap over one hour starts new section`() {
        val items = listOf(
            message(2, Author.Companion, Duration.ofHours(1).plusSeconds(1)),
            message(1, Author.Me, Duration.ZERO)
        ).toItems()

        assertEquals(listOf(2L, 1L), items.headers().map { it.messageId })
        assertEquals(TimeHeaderUi(messageId = 2, day = "Thursday", time = "12:59"), items[1])
    }

    @Test
    fun `same author within 20 seconds is grouped`() {
        val items = listOf(
            message(2, Author.Companion, Duration.ofSeconds(19)),
            message(1, Author.Companion, Duration.ZERO)
        ).toItems()

        assertEquals(listOf(false, true), items.messages().map { it.isGroupedWithNext })
    }

    @Test
    fun `same author after 20 seconds is not grouped`() {
        val items = listOf(
            message(2, Author.Companion, Duration.ofSeconds(20)),
            message(1, Author.Companion, Duration.ZERO)
        ).toItems()

        assertFalse(items.messages().last().isGroupedWithNext)
    }

    @Test
    fun `different author within 20 seconds is not grouped`() {
        val items = listOf(
            message(2, Author.Companion, Duration.ofSeconds(5)),
            message(1, Author.Me, Duration.ZERO)
        ).toItems()

        assertFalse(items.messages().last().isGroupedWithNext)
    }

    @Test
    fun `author is mapped to message type`() {
        val items = listOf(
            message(2, Author.Companion, Duration.ofSeconds(30)),
            message(1, Author.Me, Duration.ZERO)
        ).toItems()

        assertEquals(listOf(MessageType.Incoming, MessageType.Outgoing), items.messages().map { it.type })
    }
}

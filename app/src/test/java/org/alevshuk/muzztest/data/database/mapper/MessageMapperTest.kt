package org.alevshuk.muzztest.data.database.mapper

import org.alevshuk.muzztest.data.database.entity.MessageEntity
import org.alevshuk.muzztest.data.mapper.toData
import org.alevshuk.muzztest.data.mapper.toDomain
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

class MessageMapperTest {

    private val sentAt = Instant.parse("2026-12-10T11:59:30.123Z")

    @Test
    fun `entity is mapped to domain`() {
        val entity = MessageEntity(
            id = 7,
            text = "Hello",
            author = Author.Companion,
            sentAt = sentAt.toEpochMilli(),
            isRead = true
        )

        assertEquals(
            Message(id = 7, text = "Hello", author = Author.Companion, sentAt = sentAt, isRead = true),
            entity.toDomain()
        )
    }

    @Test
    fun `domain to data round trip keeps all fields`() {
        val message = Message(id = 3, text = "Hi", author = Author.Me, sentAt = sentAt, isRead = false)

        assertEquals(message, message.toData().toDomain())
    }
}

package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.runBlocking
import org.alevshuk.muzztest.data.database.dao.MessageDao
import org.alevshuk.muzztest.data.database.entity.MessageEntity
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

class ChatRepositoryImplTest {

    private val sentAt = Instant.parse("2026-12-10T11:59:00Z")

    private val messageDao = FakeMessageDao()

    private val repository = ChatRepositoryImpl(messageDao)

    @Test
    fun `observeMessages maps entities to domain`() = runBlocking {
        messageDao.messages.value = listOf(
            MessageEntity(id = 1, text = "Hi", author = Author.Me, sentAt = sentAt.toEpochMilli(), isRead = true)
        )

        assertEquals(
            listOf(Message(id = 1, text = "Hi", author = Author.Me, sentAt = sentAt, isRead = true)),
            repository.observeMessages().first()
        )
    }

    @Test
    fun `sendMessage inserts mapped entity`() = runBlocking {
        val message = Message(id = 0, text = "Hello", author = Author.Companion, sentAt = sentAt, isRead = false)

        repository.sendMessage(message)

        assertEquals(
            listOf(MessageEntity(id = 0, text = "Hello", author = Author.Companion, sentAt = sentAt.toEpochMilli(), isRead = false)),
            messageDao.messages.value
        )
        assertEquals(listOf(message), repository.observeMessages().first())
    }

    @Test
    fun `companion reply marks my messages as read`() = runBlocking {
        messageDao.messages.value = listOf(
            MessageEntity(id = 1, text = "Hi", author = Author.Me, sentAt = sentAt.toEpochMilli(), isRead = false)
        )

        repository.sendMessage(
            Message(id = 2, text = "Hey", author = Author.Companion, sentAt = sentAt.plusSeconds(5), isRead = false)
        )

        assertEquals(listOf(true, false), repository.observeMessages().first().map { it.isRead })
    }

    private class FakeMessageDao : MessageDao {

        val messages = MutableStateFlow(emptyList<MessageEntity>())

        override fun observeMessages(): Flow<List<MessageEntity>> = messages

        override suspend fun insert(message: MessageEntity) = messages.update { it + message }

        override suspend fun markAsReadBy(reader: Author) = messages.update { entities ->
            entities.map { if (it.author != reader) it.copy(isRead = true) else it }
        }
    }
}

package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.runBlocking
import org.alevshuk.muzztest.data.local.ChatLocalDataSource
import org.alevshuk.muzztest.data.local.entity.MessageEntity
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

class ChatRepositoryImplTest {

    private val sentAt = Instant.parse("2026-12-10T11:59:00Z")

    private val dataSource = FakeChatLocalDataSource()

    private val repository = ChatRepositoryImpl(dataSource)

    @Test
    fun `observeMessages maps entities to domain`() = runBlocking {
        dataSource.messages.value = listOf(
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
            dataSource.messages.value
        )
        assertEquals(listOf(message), repository.observeMessages().first())
    }

    private class FakeChatLocalDataSource : ChatLocalDataSource {

        val messages = MutableStateFlow(emptyList<MessageEntity>())

        override fun observeMessages(): Flow<List<MessageEntity>> = messages

        override suspend fun insertMessage(message: MessageEntity) = messages.update { it + message }
    }
}

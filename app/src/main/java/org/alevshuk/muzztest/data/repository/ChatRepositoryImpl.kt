package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.alevshuk.muzztest.data.mock.mockMessages
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.koin.core.annotation.Single
import java.time.Instant

@Single
class ChatRepositoryImpl : ChatRepository {

    private val messages = MutableStateFlow(mockMessages())

    override fun observeMessages(): Flow<List<Message>> = messages.asStateFlow()

    override suspend fun sendMessage(text: String, author: Author) {
        messages.update { current ->
            current + Message(
                id = (current.maxOfOrNull { it.id } ?: 0) + 1,
                text = text,
                author = author,
                sentAt = Instant.now(),
                isRead = false
            )
        }
    }
}

package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.koin.core.annotation.Single

@Single
class ChatRepositoryImpl : ChatRepository {

    override fun observeMessages(): Flow<List<Message>> = flowOf(
        listOf(
            Message(id = 1, text = "Hi!"),
            Message(id = 2, text = "Hello, how are you?")
        )
    )
}

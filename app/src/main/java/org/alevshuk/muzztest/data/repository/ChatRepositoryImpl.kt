package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.alevshuk.muzztest.data.local.ChatLocalDataSource
import org.alevshuk.muzztest.data.local.entity.MessageEntity
import org.alevshuk.muzztest.data.local.mapper.toData
import org.alevshuk.muzztest.data.local.mapper.toDomain
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.koin.core.annotation.Single

@Single
class ChatRepositoryImpl(
    private val localDataSource: ChatLocalDataSource
) : ChatRepository {

    override fun observeMessages(): Flow<List<Message>> = localDataSource
        .observeMessages()
        .map { messages -> messages.map(MessageEntity::toDomain) }

    override suspend fun sendMessage(message: Message) {
        localDataSource.insertMessage(message.toData())
    }
}

package org.alevshuk.muzztest.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.alevshuk.muzztest.data.database.dao.MessageDao
import org.alevshuk.muzztest.data.database.entity.MessageEntity
import org.alevshuk.muzztest.data.database.mapper.toData
import org.alevshuk.muzztest.data.database.mapper.toDomain
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.koin.core.annotation.Single

@Single
class ChatRepositoryImpl(
    private val messageDao: MessageDao
) : ChatRepository {

    override fun observeMessages(): Flow<List<Message>> = messageDao
        .observeMessages()
        .map { messages -> messages.map(MessageEntity::toDomain) }

    override suspend fun sendMessage(message: Message) {
        messageDao.insert(message.toData())
    }
}

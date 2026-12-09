package org.alevshuk.muzztest.data.local

import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.data.local.dao.MessageDao
import org.alevshuk.muzztest.data.local.entity.MessageEntity
import org.koin.core.annotation.Single

@Single(binds = [ChatLocalDataSource::class])
class ChatLocalDataSourceImpl(
    private val messageDao: MessageDao
) : ChatLocalDataSource {

    override fun observeMessages(): Flow<List<MessageEntity>> = messageDao.observeMessages()

    override suspend fun insertMessage(message: MessageEntity) = messageDao.insert(message)
}

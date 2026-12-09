package org.alevshuk.muzztest.data.local

import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.data.local.entity.MessageEntity

interface ChatLocalDataSource {
    fun observeMessages(): Flow<List<MessageEntity>>

    suspend fun insertMessage(message: MessageEntity)
}

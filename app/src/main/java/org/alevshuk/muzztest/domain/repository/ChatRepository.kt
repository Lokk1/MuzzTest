package org.alevshuk.muzztest.domain.repository

import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message

interface ChatRepository {
    fun observeMessages(): Flow<List<Message>>

    suspend fun sendMessage(text: String, author: Author)
}

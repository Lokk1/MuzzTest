package org.alevshuk.muzztest.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.data.local.entity.MessageEntity

@Dao
interface MessageDao {

    @Query("SELECT * FROM messages ORDER BY sentAt DESC")
    fun observeMessages(): Flow<List<MessageEntity>>

    @Insert
    suspend fun insert(message: MessageEntity)
}

package org.alevshuk.muzztest.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.data.database.entity.MessageEntity

@Dao
interface MessageDao {

    @Query("SELECT * FROM messages ORDER BY sentAt DESC, id DESC")
    fun observeMessages(): Flow<List<MessageEntity>>

    @Insert
    suspend fun insert(message: MessageEntity)
}

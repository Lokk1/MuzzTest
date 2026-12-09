package org.alevshuk.muzztest.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import org.alevshuk.muzztest.data.database.entity.MessageEntity
import org.alevshuk.muzztest.domain.model.Author

@Dao
interface MessageDao {

    @Query("SELECT * FROM messages ORDER BY sentAt DESC, id DESC")
    fun observeMessages(): Flow<List<MessageEntity>>

    @Insert
    suspend fun insert(message: MessageEntity)

    @Query("UPDATE messages SET isRead = 1 WHERE author != :reader AND isRead = 0")
    suspend fun markAsReadBy(reader: Author)

    @Transaction
    suspend fun insertAndMarkRead(message: MessageEntity) {
        markAsReadBy(message.author)
        insert(message)
    }
}

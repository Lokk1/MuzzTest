package org.alevshuk.muzztest.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.alevshuk.muzztest.domain.model.Author

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val text: String,
    val author: Author,
    val sentAt: Long,
    val isRead: Boolean
)

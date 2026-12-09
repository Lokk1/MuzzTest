package org.alevshuk.muzztest.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import org.alevshuk.muzztest.data.database.dao.MessageDao
import org.alevshuk.muzztest.data.database.entity.MessageEntity

@Database(entities = [MessageEntity::class], version = 1)
abstract class ChatDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
}

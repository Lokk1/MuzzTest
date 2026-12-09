package org.alevshuk.muzztest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import org.alevshuk.muzztest.data.local.dao.MessageDao
import org.alevshuk.muzztest.data.local.entity.MessageEntity

@Database(entities = [MessageEntity::class], version = 1)
abstract class ChatDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
}

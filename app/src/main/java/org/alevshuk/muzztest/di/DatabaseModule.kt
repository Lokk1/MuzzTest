package org.alevshuk.muzztest.di

import android.content.Context
import androidx.room.Room
import org.alevshuk.muzztest.data.database.ChatDatabase
import org.alevshuk.muzztest.data.database.PrepopulateCallback
import org.alevshuk.muzztest.data.database.dao.MessageDao
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
class DatabaseModule {

    @Single
    fun database(
        context: Context
    ): ChatDatabase = Room
        .databaseBuilder(context, ChatDatabase::class.java, "chat.db")
        .addCallback(PrepopulateCallback)
        .build()

    @Single
    fun messageDao(
        database: ChatDatabase
    ): MessageDao = database.messageDao()
}

package org.alevshuk.muzztest.data.database

import android.database.sqlite.SQLiteDatabase
import androidx.core.content.contentValuesOf
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import org.alevshuk.muzztest.data.mapper.toData
import org.alevshuk.muzztest.data.mock.mockMessages

object PrepopulateCallback : RoomDatabase.Callback() {

    override fun onCreate(db: SupportSQLiteDatabase) {
        mockMessages()
            .map { it.toData() }
            .forEach { message ->
                db.insert(
                    "messages",
                    SQLiteDatabase.CONFLICT_ABORT,
                    contentValuesOf(
                        "id" to message.id,
                        "text" to message.text,
                        "author" to message.author.name,
                        "sentAt" to message.sentAt,
                        "isRead" to message.isRead
                    )
                )
            }
    }
}

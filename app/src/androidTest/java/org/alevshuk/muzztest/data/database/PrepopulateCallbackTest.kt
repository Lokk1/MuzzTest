package org.alevshuk.muzztest.data.database

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.alevshuk.muzztest.data.mapper.toData
import org.alevshuk.muzztest.data.mock.mockMessages
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PrepopulateCallbackTest {

    private lateinit var database: ChatDatabase

    @Before
    fun setUp() {
        database = Room
            .inMemoryDatabaseBuilder(InstrumentationRegistry.getInstrumentation().targetContext, ChatDatabase::class.java)
            .addCallback(PrepopulateCallback)
            .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun newDatabaseContainsMockConversation() = runBlocking {
        val stored = database.messageDao().observeMessages().first()

        assertEquals(
            mockMessages().map { it.toData().copy(sentAt = 0) },
            stored.map { it.copy(sentAt = 0) }
        )
    }
}

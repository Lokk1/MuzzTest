package org.alevshuk.muzztest.data.database

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.alevshuk.muzztest.data.database.dao.MessageDao
import org.alevshuk.muzztest.data.database.entity.MessageEntity
import org.alevshuk.muzztest.domain.model.Author
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MessageDaoTest {

    private lateinit var database: ChatDatabase

    private lateinit var dao: MessageDao

    @Before
    fun setUp() {
        database = Room
            .inMemoryDatabaseBuilder(InstrumentationRegistry.getInstrumentation().targetContext, ChatDatabase::class.java)
            .build()
        dao = database.messageDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    private fun entity(id: Long, author: Author, sentAt: Long) = MessageEntity(
        id = id,
        text = "message $id",
        author = author,
        sentAt = sentAt,
        isRead = false
    )

    @Test
    fun messagesAreOrderedNewestFirst() = runBlocking {
        dao.insert(entity(1, Author.Me, sentAt = 1_000))
        dao.insert(entity(2, Author.Me, sentAt = 2_000))

        assertEquals(listOf(2L, 1L), dao.observeMessages().first().map { it.id })
    }

    @Test
    fun messagesWithSameTimeAreOrderedByIdDescending() = runBlocking {
        dao.insert(entity(1, Author.Me, sentAt = 1_000))
        dao.insert(entity(2, Author.Companion, sentAt = 1_000))

        assertEquals(listOf(2L, 1L), dao.observeMessages().first().map { it.id })
    }

    @Test
    fun insertAndMarkReadMarksOnlyOtherAuthorMessagesAsRead() = runBlocking {
        dao.insert(entity(1, Author.Me, sentAt = 1_000))
        dao.insert(entity(2, Author.Companion, sentAt = 2_000))

        dao.insertAndMarkRead(entity(3, Author.Companion, sentAt = 3_000))

        assertEquals(
            mapOf(3L to false, 2L to false, 1L to true),
            dao.observeMessages().first().associate { it.id to it.isRead }
        )
    }
}

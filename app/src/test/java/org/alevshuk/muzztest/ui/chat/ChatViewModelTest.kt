package org.alevshuk.muzztest.ui.chat

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.alevshuk.muzztest.ui.chat.model.MessageType
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {

    private val repository = FakeChatRepository()

    private lateinit var viewModel: ChatViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = ChatViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect() }
    }

    @Test
    fun `sender is me by default`() = runTest {
        collectUiState()

        assertFalse(viewModel.uiState.value.isSendingAsCompanion)
    }

    @Test
    fun `toggle sender switches between me and companion`() = runTest {
        collectUiState()

        viewModel.onToggleSender()
        assertTrue(viewModel.uiState.value.isSendingAsCompanion)

        viewModel.onToggleSender()
        assertFalse(viewModel.uiState.value.isSendingAsCompanion)
    }

    @Test
    fun `sent message is saved from current sender`() = runTest {
        viewModel.onToggleSender()
        viewModel.onSendMessage("Hi")

        val message = repository.messages.value.single()
        assertEquals("Hi", message.text)
        assertEquals(Author.Companion, message.author)
        assertFalse(message.isRead)
    }

    @Test
    fun `sent message appears in ui state`() = runTest {
        collectUiState()

        viewModel.onSendMessage("Hello")

        val message = viewModel.uiState.value.items.filterIsInstance<MessageUi>().single()
        assertEquals("Hello", message.text)
        assertEquals(MessageType.Outgoing, message.type)
    }

    private class FakeChatRepository : ChatRepository {

        val messages = MutableStateFlow(emptyList<Message>())

        override fun observeMessages(): Flow<List<Message>> = messages

        override suspend fun sendMessage(message: Message) = messages.update { listOf(message) + it }
    }
}

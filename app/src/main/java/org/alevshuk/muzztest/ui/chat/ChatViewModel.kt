package org.alevshuk.muzztest.ui.chat

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.alevshuk.muzztest.ui.chat.model.mockMessages
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class ChatViewModel(
    private val chatRepository: ChatRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState(messages = mockMessages))
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
}

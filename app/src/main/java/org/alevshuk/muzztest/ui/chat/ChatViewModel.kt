package org.alevshuk.muzztest.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.alevshuk.muzztest.domain.model.Author
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.alevshuk.muzztest.ui.chat.mapper.toChatItems
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class ChatViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val sender = MutableStateFlow(Author.Me)

    val uiState: StateFlow<ChatUiState> = combine(
        chatRepository.observeMessages(),
        sender
    ) { messages, sender ->
        ChatUiState(
            items = messages.toChatItems(),
            isSendingAsCompanion = sender == Author.Companion
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        ChatUiState()
    )

    fun onSendMessage(
        text: String
    ) {
        viewModelScope.launch {
            chatRepository.sendMessage(text, sender.value)
        }
    }

    fun onToggleSender() {
        sender.update { current ->
            when (current) {
                Author.Me -> Author.Companion
                Author.Companion -> Author.Me
            }
        }
    }
}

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
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.alevshuk.muzztest.ui.chat.mapper.toUi
import org.koin.android.annotation.KoinViewModel
import java.time.Instant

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
            items = messages.toUi(),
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
            chatRepository.sendMessage(
                Message(
                    id = 0,
                    text = text,
                    author = sender.value,
                    sentAt = Instant.now(),
                    isRead = false
                )
            )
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

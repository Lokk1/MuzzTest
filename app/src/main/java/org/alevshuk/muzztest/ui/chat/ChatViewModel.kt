package org.alevshuk.muzztest.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import org.alevshuk.muzztest.domain.model.Message
import org.alevshuk.muzztest.domain.repository.ChatRepository
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class ChatViewModel(
    chatRepository: ChatRepository,
) : ViewModel() {

    val messages: StateFlow<List<Message>> = chatRepository.observeMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

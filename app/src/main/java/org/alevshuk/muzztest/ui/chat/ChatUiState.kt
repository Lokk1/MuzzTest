package org.alevshuk.muzztest.ui.chat

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.alevshuk.muzztest.ui.chat.model.ChatItemUi

data class ChatUiState(
    val items: ImmutableList<ChatItemUi> = persistentListOf(),
    val isSendingAsCompanion: Boolean = false
)

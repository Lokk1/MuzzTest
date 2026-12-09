package org.alevshuk.muzztest.ui.chat

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.alevshuk.muzztest.ui.chat.model.MessageUi

data class ChatUiState(
    val messages: ImmutableList<MessageUi> = persistentListOf(),
)

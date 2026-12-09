package org.alevshuk.muzztest.ui.chat.model

data class MessageUi(
    val id: Long,
    val text: String,
    val type: MessageType,
    val isRead: Boolean,
)

enum class MessageType {
    Outgoing,
    Incoming,
}

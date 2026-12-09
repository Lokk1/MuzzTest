package org.alevshuk.muzztest.ui.chat.model

data class MessageUi(
    val id: Long,
    val text: String,
    val type: MessageType,
    val isRead: Boolean,
    val isGroupedWithNext: Boolean
) : ChatItemUi {
    override val key: String get() = "message_$id"
}

enum class MessageType {
    Outgoing,
    Incoming,
}

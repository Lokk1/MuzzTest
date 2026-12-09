package org.alevshuk.muzztest.ui.chat.model

data class TimeHeaderUi(
    val messageId: Long,
    val day: String,
    val time: String
) : ChatItemUi {
    override val key: String get() = "header_$messageId"
}

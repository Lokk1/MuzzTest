package org.alevshuk.muzztest.ui.chat.model

data class TimeHeaderUi(
    val day: String,
    val time: String,
) : ChatItemUi {
    override val key: String get() = "header_${day}_$time"
}

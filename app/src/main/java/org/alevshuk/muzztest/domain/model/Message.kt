package org.alevshuk.muzztest.domain.model

import java.time.Instant

data class Message(
    val id: Long,
    val text: String,
    val author: Author,
    val sentAt: Instant,
    val isRead: Boolean
)

enum class Author {
    Me,
    Companion,
}

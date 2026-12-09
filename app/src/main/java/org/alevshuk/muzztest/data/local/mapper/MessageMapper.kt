package org.alevshuk.muzztest.data.local.mapper

import org.alevshuk.muzztest.data.local.entity.MessageEntity
import org.alevshuk.muzztest.domain.model.Message
import java.time.Instant

fun MessageEntity.toDomain(): Message = Message(
    id = id,
    text = text,
    author = author,
    sentAt = Instant.ofEpochMilli(sentAt),
    isRead = isRead
)

fun Message.toData(): MessageEntity = MessageEntity(
    id = id,
    text = text,
    author = author,
    sentAt = sentAt.toEpochMilli(),
    isRead = isRead
)

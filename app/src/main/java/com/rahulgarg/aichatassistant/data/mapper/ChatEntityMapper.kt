package com.rahulgarg.aichatassistant.data.mapper

import com.rahulgarg.aichatassistant.data.local.entity.ChatMessageEntity
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender

fun ChatMessage.toEntity() : ChatMessageEntity{
   return ChatMessageEntity(
       id = id,
       message = message,
       sender = sender,
       status = status ?: MessageStatus.SENT,
       timestamp = timestamp
   )
}

fun ChatMessageEntity.toDomain() : ChatMessage{
    return ChatMessage(
        id = id,
        message = message,
        sender = sender,
        status = status,
        timestamp = timestamp
    )
}
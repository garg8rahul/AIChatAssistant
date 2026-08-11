package com.rahulgarg.aichatassistant.data.mapper

import com.rahulgarg.aichatassistant.data.remote.dto.ChatRequestDto
import com.rahulgarg.aichatassistant.data.remote.dto.ChatResponseDto
import com.rahulgarg.aichatassistant.data.remote.dto.MessageDto
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.ChatRequest
import com.rahulgarg.aichatassistant.domain.model.Sender

fun ChatResponseDto.toDomain() : ChatMessage {
    return ChatMessage(
        id = System.currentTimeMillis().toString(),
        sender = Sender.AI,
        message = choices.first().message.content
    )
}

fun ChatRequest.toDto() : ChatRequestDto{
    return ChatRequestDto(
        model = "openai/gpt-4o-mini",
        messages = listOf(MessageDto(
            role = "user",
            content = message
        ))
    )
}
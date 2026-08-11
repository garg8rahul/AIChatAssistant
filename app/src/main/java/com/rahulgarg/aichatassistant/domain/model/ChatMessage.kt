package com.rahulgarg.aichatassistant.domain.model

enum class Sender{
    USER,
    AI
}

enum class MessageStatus{
    SENDING,
    SENT,
    FAILED
}

data class ChatMessage(
    val id: String,
    val message: String,
    val sender: Sender,
    val status: MessageStatus? = null,
    val timestamp: Long = System.currentTimeMillis()
)


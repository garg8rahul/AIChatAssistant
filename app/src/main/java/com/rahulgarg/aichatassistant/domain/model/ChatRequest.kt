package com.rahulgarg.aichatassistant.domain.model

data class ChatRequest(val message : String, val messageId: String? = null)
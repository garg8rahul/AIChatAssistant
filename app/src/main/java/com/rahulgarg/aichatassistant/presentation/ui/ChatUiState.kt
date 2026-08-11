package com.rahulgarg.aichatassistant.presentation.ui

import com.rahulgarg.aichatassistant.domain.model.ChatMessage

data class ChatUiState(
    val isLoading : Boolean = false,
    val messages : List<ChatMessage> = emptyList(),
    val error : String? = null
)

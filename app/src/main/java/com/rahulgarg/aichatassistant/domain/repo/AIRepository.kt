package com.rahulgarg.aichatassistant.domain.repo

import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.ChatRequest
import kotlinx.coroutines.flow.Flow

interface AIRepository {
    fun getMessages(): Flow<List<ChatMessage>>
    suspend fun askAI(request: ChatRequest)
    suspend fun deleteMessage(chatMessage: ChatMessage)
    suspend fun clearChat()
}
package com.rahulgarg.aichatassistant.data.remote.api

import com.rahulgarg.aichatassistant.data.remote.dto.ChatRequestDto
import com.rahulgarg.aichatassistant.data.remote.dto.ChatResponseDto
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface GeminiApi {
    @POST("v1/chat/completions")
    suspend fun askAI(
        @Body request : ChatRequestDto
    ) : ChatResponseDto
}
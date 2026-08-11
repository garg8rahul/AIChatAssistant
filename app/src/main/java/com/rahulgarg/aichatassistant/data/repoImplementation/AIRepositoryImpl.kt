package com.rahulgarg.aichatassistant.data.repoImplementation


import android.util.Log
import com.rahulgarg.aichatassistant.BuildConfig
import com.rahulgarg.aichatassistant.data.local.dao.ChatDao
import com.rahulgarg.aichatassistant.data.local.entity.ChatMessageEntity
import com.rahulgarg.aichatassistant.data.mapper.toDomain
import com.rahulgarg.aichatassistant.data.mapper.toDto
import com.rahulgarg.aichatassistant.data.mapper.toEntity
import com.rahulgarg.aichatassistant.data.remote.api.GeminiApi
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.ChatRequest
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender
import com.rahulgarg.aichatassistant.domain.repo.AIRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AIRepositoryImpl @Inject constructor(
    private val api: GeminiApi,
    private val chatDao: ChatDao
) : AIRepository {

    override fun getMessages(): Flow<List<ChatMessage>> {
        return chatDao.getAllMessage().map{entityList->
            entityList.map {entity->
                entity.toDomain()
            }
        }
    }

    override suspend fun askAI(chatRequest: ChatRequest) {

        val userMessage = if(chatRequest.messageId != null){
            ChatMessage(
                id = chatRequest.messageId,
                message = chatRequest.message,
                sender = Sender.USER,
                status = MessageStatus.SENDING
            )
        }else {
            ChatMessage(
                id = System.currentTimeMillis().toString(),
                message = chatRequest.message,
                sender = Sender.USER,
                status = MessageStatus.SENDING
            )
        }

        if (chatRequest.messageId != null) {
            chatDao.updateMessageStatus(
                messageId = chatRequest.messageId,
                status = MessageStatus.SENDING
            )
        } else {
            chatDao.insertMessage(userMessage.toEntity())
        }


        try {
            val response = api.askAI(
                chatRequest.toDto()
            )
            chatDao.updateMessageStatus(
                messageId = userMessage.id,
                status = MessageStatus.SENT
            )
            val aiMessage = response.toDomain()
            chatDao.insertMessage(aiMessage.toEntity())

            Log.d("OpenRouter", "Request = $chatRequest")
            Log.d("OpenRouter", "Response = $response")

        }catch (e : Exception){
            chatDao.updateMessageStatus(
                messageId = userMessage.id,
                status = MessageStatus.FAILED
            )
            e.printStackTrace()
            Log.e("OpenRouter", e.stackTraceToString())
            throw e
        }

    }

    override suspend fun deleteMessage(chatMessage: ChatMessage) {
        chatDao.deleteMessage(
            chatMessage.toEntity()
        )
    }

    override suspend fun clearChat() {
        chatDao.clearChat()
    }
}
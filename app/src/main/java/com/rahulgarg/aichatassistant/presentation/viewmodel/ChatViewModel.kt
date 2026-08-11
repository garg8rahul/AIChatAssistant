package com.rahulgarg.aichatassistant.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.ChatRequest
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender
import com.rahulgarg.aichatassistant.domain.repo.AIRepository
import com.rahulgarg.aichatassistant.presentation.ui.ChatUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository : AIRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeMessages()
    }

    fun observeMessages(){
        viewModelScope.launch {
            repository.getMessages().collect{messages ->
                _uiState.update {
                    it.copy(
                        messages = messages
                    )
                }
            }
        }
    }

    fun retryMessage(chatMessage: ChatMessage){
        val request = ChatRequest(
            message = chatMessage.message,
            messageId = chatMessage.id
        )
        askAI(request = request)
    }

    fun askAI(
        request: ChatRequest,
    ){
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }
            try {
                repository.askAI(request)
            } catch (e : IOException){
                _uiState.update {state->
                    state.copy(
                        error = "No Internet"
                    )
                }
            }
            catch (e : HttpException){
                _uiState.update {state->
                    state.copy(
                        error = "Server Error"
                    )
                }
            } catch (e : Exception){
                _uiState.update {state->
                    state.copy(
                        error = e.message ?: "Something went wrong"
                    )
                }
            } finally {
                _uiState.update {
                    it.copy(
                        isLoading = false
                    )
                }
            }

        }
    }

    fun deleteMessage(chatMessage: ChatMessage){
        viewModelScope.launch {
            repository.deleteMessage(chatMessage)
        }
    }

    fun clearChat(){
        viewModelScope.launch {
            repository.clearChat()
        }
    }

}
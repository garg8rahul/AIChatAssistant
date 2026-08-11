package com.rahulgarg.aichatassistant.data.remote.dto

data class ChatRequestDto(val model : String, val messages: List<MessageDto>)

data class MessageDto(val role : String, val content : String)


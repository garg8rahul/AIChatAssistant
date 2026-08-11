package com.rahulgarg.aichatassistant.data.remote.dto

data class ChatResponseDto (val choices : List<ChoicesDto>)
data class ChoicesDto (val message: MessageDto)
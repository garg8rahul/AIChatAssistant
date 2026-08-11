package com.rahulgarg.aichatassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender

@Entity(tableName = "message")
data class ChatMessageEntity (
    @PrimaryKey
    val id : String,
    val message : String,
    val sender : Sender,
    val status : MessageStatus,
    val timestamp : Long
)
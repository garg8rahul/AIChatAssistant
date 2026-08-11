package com.rahulgarg.aichatassistant.data.local.converter

import androidx.room.TypeConverter
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender

class Converters {

    @TypeConverter
    fun fromSender(sender: Sender): String{
        return sender.name
    }

    @TypeConverter
    fun toSender(value: String): Sender{
        return Sender.valueOf(value)
    }

    @TypeConverter
    fun fromStatus(status: MessageStatus) : String{
        return status.name
    }

    @TypeConverter
    fun toStatus(value : String): MessageStatus{
        return MessageStatus.valueOf(value)
    }
}
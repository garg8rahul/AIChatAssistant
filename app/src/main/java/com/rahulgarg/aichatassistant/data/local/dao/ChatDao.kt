package com.rahulgarg.aichatassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.rahulgarg.aichatassistant.data.local.entity.ChatMessageEntity
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {

    @Query("SELECT * FROM message ORDER by timestamp ASC")
    fun getAllMessage() : Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity)

    @Update
    suspend fun updateMessage(message: ChatMessageEntity)

    @Query("DELETE FROM message")
    suspend fun clearChat()

    @Query("UPDATE message SET status = :status WHERE id = :messageId")
    suspend fun updateMessageStatus(
        messageId : String,
        status: MessageStatus
    )

    @Delete
    suspend fun deleteMessage(entity : ChatMessageEntity)
}
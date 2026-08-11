package com.rahulgarg.aichatassistant.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.rahulgarg.aichatassistant.data.local.converter.Converters
import com.rahulgarg.aichatassistant.data.local.dao.ChatDao
import com.rahulgarg.aichatassistant.data.local.entity.ChatMessageEntity

@Database(
    entities = [ChatMessageEntity::class],
    version = 1,
    exportSchema = false
)

@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
}
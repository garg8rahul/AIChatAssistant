package com.rahulgarg.aichatassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.rahulgarg.aichatassistant.presentation.ui.ChatScreen
import com.rahulgarg.aichatassistant.presentation.ui.theme.AIChatAssistantTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AIChatAssistantTheme {
                ChatScreen()
            }
        }
    }
}


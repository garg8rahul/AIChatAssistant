package com.rahulgarg.aichatassistant.presentation.ui.component

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.Sender

@Composable
fun ChatBubble(
    message : ChatMessage,
    onLongPress : (ChatMessage) -> Unit
){
    val isUser = message.sender == Sender.USER

    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier.combinedClickable(
                onClick = {},
                onLongClick = {
                    onLongPress(message)
                }
            )
                .widthIn(max = 280.dp),
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = if(isUser) Color(0xFF1976D2) else Color(0xFFF1F1F1)
            )
        ) {
            Text(
                text= message.message,
                modifier = Modifier.padding(8.dp),
                color = if(isUser) Color.White else Color.Black
            )
        }
    }
}
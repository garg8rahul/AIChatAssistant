package com.rahulgarg.aichatassistant.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.magnifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.MessageStatus
import com.rahulgarg.aichatassistant.domain.model.Sender
import com.rahulgarg.aichatassistant.utils.formatTime

@Composable
fun MessageBubble(
    message : ChatMessage,
    retry : () -> Unit,
    onLongPress:()-> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(
                horizontal = 12.dp,
                vertical = 8.dp
            ),
        horizontalArrangement =
        if(message.sender == Sender.USER)
            Arrangement.End
        else
            Arrangement.Start
    ) {
        Surface(
            modifier = Modifier
                .widthIn(min = 70.dp, max = 280.dp)
                .combinedClickable(
                onClick = {},
                onLongClick = onLongPress,
            ),
            shadowElevation = 1.dp,
            tonalElevation = 2.dp,
            color = if(message.sender == Sender.USER) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.surfaceVariant,
            shape =
                if (message.sender == Sender.USER) {
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = 16.dp,
                        bottomEnd = 4.dp
                    )
                } else {
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = 4.dp,
                        bottomEnd = 16.dp
                    )
                }
        ) {
            Column(
                modifier = Modifier.padding(horizontal =
                    8.dp, vertical = 6.dp),
                horizontalAlignment =
                    if(message.sender == Sender.USER)
                        Alignment.End
                    else
                        Alignment.Start
            ) {
                Text(text = message.message,
                    color =
                        if (message.sender == Sender.USER)
                            MaterialTheme.colorScheme.onPrimary
                        else
                            MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = formatTime(message.timestamp),
                        fontSize = 10.sp,
                        color = if (message.sender == Sender.USER)
                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.55f)
                        else
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    if (message.sender == Sender.USER){
                        MessageStatusView(message.status)
                    }
                    if(message.status == MessageStatus.FAILED){
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Retry",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.clickable(
                                    onClick = retry
                                )
                            )
                        }
                    }

                }

            }
        }
    }
}

@Composable
private fun MessageStatusView(
    status: MessageStatus?
) {
    when (status) {

        MessageStatus.SENDING -> {
            Text(
                text = "⏳",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }

        MessageStatus.SENT -> {
            Text(
                text = "✓",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }

        MessageStatus.FAILED -> {
            Text(
                text = "❌",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.error
            )
        }

        else -> {}
    }
}
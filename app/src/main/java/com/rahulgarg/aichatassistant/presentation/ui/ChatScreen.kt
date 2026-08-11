package com.rahulgarg.aichatassistant.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CopyAll
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rahulgarg.aichatassistant.domain.model.ChatMessage
import com.rahulgarg.aichatassistant.domain.model.ChatRequest
import com.rahulgarg.aichatassistant.presentation.ui.component.ChatOptionItem
import com.rahulgarg.aichatassistant.presentation.ui.component.MessageBubble
import com.rahulgarg.aichatassistant.presentation.ui.component.TypingIndicator
import com.rahulgarg.aichatassistant.presentation.ui.theme.Surface
import com.rahulgarg.aichatassistant.presentation.viewmodel.ChatViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    viewmodel : ChatViewModel = hiltViewModel()
) {
    val clipboardManager = LocalClipboardManager.current
    val uiState by  viewmodel.uiState.collectAsState()
    var message by rememberSaveable() {
        mutableStateOf("")
    }
    var showMenu by remember {
        mutableStateOf(false)
    }
    var showClearDialog by remember {
        mutableStateOf(false)
    }
    var selectedMessage by remember {
        mutableStateOf<ChatMessage?>(null)
    }
    var showDeleteDialog by remember {
        mutableStateOf(false)
    }
    val sheetState = rememberModalBottomSheetState()
    val snackbarHostState = remember {
        SnackbarHostState()
    }
    val scope = rememberCoroutineScope()


    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            )
        },
        topBar = {
            TopAppBar(
                title = {
                    Column{
                        Text(
                            text = "\uD83E\uDD16 AI Chat Assistant",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = "Powered by OpenRouter",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.Gray
                        )
                    }
                } ,
                actions = {
                    IconButton(
                        onClick = {
                            showMenu = true
                        }
                    ) {
                        Text(":")
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = {
                            showMenu = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text("Clear Chat")
                            },
                            onClick = {
                                showMenu = false
                                showClearDialog = true
                            }
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .background(Color.White)
                .padding(padding)
        ) {
            val lazyState = rememberLazyListState()
            LaunchedEffect(uiState.messages.size) {
                if (uiState.messages.isNotEmpty()) {
                    lazyState.animateScrollToItem(
                        uiState.messages.lastIndex
                    )
                }
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                state = lazyState
            ) {
                items(uiState.messages) { message ->
                    MessageBubble(
                        message = message,
                        retry = {
                            viewmodel.retryMessage(
                                message
                            )
                        },
                        onLongPress = {
                            selectedMessage = message
                        }
                    )
                }
                if (uiState.isLoading) {
                    item {
                        TypingIndicator()
                    }
                }
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shadowElevation = 2.dp,
                tonalElevation = 3.dp,
                shape = RoundedCornerShape(28.dp)
            ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = message,
                    onValueChange = {
                        message = it
                    },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(
                        color = Color.Black
                    ),
                    placeholder = {
                        Text(
                            "Ask Anything...",
                            color = Color.Gray
                        )
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    )
                )
                IconButton(
                    enabled = message.isNotBlank(),
                    modifier = Modifier.size(52.dp)
                        .background(
                            if (message.isNotBlank())
                                MaterialTheme.colorScheme.primary
                            else
                                Color.LightGray,
                            CircleShape
                        ),
                    onClick = {
                        val usermessage = message
                        viewmodel.askAI(
                            ChatRequest(
                                message = usermessage
                            )
                        )
                        message = ""
                    }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.Send,
                        tint = Color.White,
                        contentDescription = "Send"
                    )
                }
            }
        }
        }
    }

    if (selectedMessage != null){
        ModalBottomSheet(
            sheetState = sheetState,
            onDismissRequest = {
                selectedMessage = null
            }
        ) {

            ChatOptionItem(
                title = "Copy",
                icon = Icons.Default.CopyAll
            ) {
                selectedMessage?.let {
                    clipboardManager.setText(
                        AnnotatedString(it.message)
                    )
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "Message Copied"
                        )
                    }
                    selectedMessage = null
                }
            }

            ChatOptionItem(
                title = "Delete",
                icon = Icons.Default.Delete
            ) {
                scope.launch {
                    sheetState.hide()
                        showDeleteDialog = true
                }
            }
        }
    }

    if(showDeleteDialog){
        AlertDialog(
            onDismissRequest = {
                selectedMessage = null
            },
            title = {
                Text("Delete Message")
            },
            text = {
                Text("Are you sure you want to delete?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        selectedMessage?.let {
                            viewmodel.deleteMessage(it)
                        }
                        showDeleteDialog = false
                        selectedMessage = null
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showClearDialog){
        AlertDialog(
            title = {
                Text("Clear Chat")
            },
            onDismissRequest = {
                showClearDialog = false
            },
            text = {
                Text("Are you sure you want to clear chat")
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewmodel.clearChat()
                        showClearDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        showClearDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}
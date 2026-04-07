package com.lifecare.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.lifecare.app.ui.theme.GreenPrimary
import kotlinx.coroutines.delay

@Composable
fun ChatScreen() {
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val messages = remember { 
        mutableStateListOf(
            Message("LifeCare AI", "Hi! I'm your personal care assistant. How can I help you today? 😊", isUser = false),
            Message("You", "Thanks! I need some motivation.", isUser = true)
        ) 
    }

    // Auto-scroll to bottom
    LaunchedEffect(messages.size) {
        listState.animateScrollToItem(messages.size)
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Chat Header
        TopAppBar(
            title = { Text("LifeCare AI", fontWeight = FontWeight.Bold) }
        )

        // Messages
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            reverseLayout = false
        ) {
            items(messages) { message ->
                MessageBubble(message)
            }
        }

        // Input
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                placeholder = { Text("Type your message...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                trailingIcon = {
                    IconButton(onClick = {
                        if (messageText.isNotBlank()) {
                            messages.add(Message("You", messageText, true))
                            messageText = ""
                            // TODO: Send to Gemini
                            // TODO: Real Gemini integration
                            LaunchedEffect(Unit) {
                                val aiResponse = GeminiClient(LocalContext.current).chat(messageText)
                                delay(1000)
                                messages.add(Message("LifeCare AI", aiResponse, false))
                            }
                        }
                    }) {
                        Icon(Icons.Filled.Send, contentDescription = "Send", tint = GreenPrimary)
                    }
                }
            )
        }
    }
}

@Composable
fun MessageBubble(message: Message) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .padding(4.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (message.isUser) GreenPrimary else Color(0xFFE3F2FD)
            ),
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (message.isUser) 20.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 20.dp
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = message.sender,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

data class Message(val sender: String, val text: String, val isUser: Boolean)


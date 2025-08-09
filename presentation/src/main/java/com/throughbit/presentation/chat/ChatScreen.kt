package com.throughbit.presentation.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import java.util.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Send
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.VisualTransformation
import com.throughbit.composecomponents.ThroughBitTextField
import com.throughbit.domain.entity.Chat
import java.text.SimpleDateFormat

@Composable
fun ChatScreen(viewModel: ChatViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val chatList by viewModel.chatList.collectAsState()
    var message by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val tts = remember { mutableStateOf<TextToSpeech?>(null) }

    LaunchedEffect(Unit) {
        tts.value = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) {
                tts.value?.language = Locale.getDefault()
            }
        }
    }


    // Speak bot messages automatically when they arrive
    LaunchedEffect(chatList.size) {
        if (chatList.isNotEmpty()) {
            val lastMsg = chatList.last()
            if (lastMsg.sender == "assistant") {
                tts.value?.speak(lastMsg.message, TextToSpeech.QUEUE_FLUSH, null, null)
            }
            listState.animateScrollToItem(chatList.size - 1)
        }
    }

    // --- Voice Input ---
    val voiceLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spokenText = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
            if (!spokenText.isNullOrBlank()) {
                message = spokenText
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Chat Messages
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            state = listState
        ) {
            items(chatList) { chat ->
                ChatBubble(chat = chat)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Text input
            Box(modifier = Modifier.weight(1f)) {
                ThroughBitTextField(
                    backgroundColor = Color.White,
                    borderRadius = 24.dp,
                    placeholderText = "Type or speak a message...",
                    textColor = Color.Black,
                    textStyle = MaterialTheme.typography.bodyMedium,
                    characterChangedCallback = { message = it },
                    initialValue = message,
                    visualTransformation = VisualTransformation.None,
                    borderColor = Color(0xFF1E88E5)
                )
            }

            // Send button
            IconButton(
                onClick = {
                    val trimmed = message.trim()
                    if (trimmed.isNotEmpty()) {
                        viewModel.sendMessage(trimmed)
                        message = ""
                    }
                },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send",
                    tint = Color(0xFF1E88E5)
                )
            }

            // Mic button
            IconButton(
                onClick = {
                    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                        )
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
                    }
                    voiceLauncher.launch(intent)
                },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Voice",
                    tint = Color(0xFF1E88E5)
                )
            }
        }
    }
}

@Composable
fun ChatBubble(chat: Chat) {
    val isUser = chat.sender == "user"
    val bubbleColor = if (isUser) Color(0xFF1E88E5) else Color.White
    val textColor = if (isUser) Color.White else Color.Black
    val bubbleShape = if (isUser) {
        RoundedCornerShape(16.dp, 0.dp, 16.dp, 16.dp)
    } else {
        RoundedCornerShape(0.dp, 16.dp, 16.dp, 16.dp)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        Surface(
            color = bubbleColor,
            shape = bubbleShape,
            tonalElevation = 2.dp,
            shadowElevation = 4.dp
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = chat.message,
                    fontSize = 16.sp,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = formatTimestamp(chat.timestamp),
                    fontSize = 12.sp,
                    color = if (isUser) Color(0xFFBBDEFB) else Color.Gray
                )
            }
        }
    }
}

private fun formatTimestamp(timestamp: Long): String {
    return SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(timestamp))
}

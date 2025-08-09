package com.throughbit.presentation.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.throughbit.domain.entity.Chat
import com.throughbit.domain.usecase.AddChatUseCase
import com.throughbit.domain.usecase.DeleteAllChatsUseCase
import com.throughbit.domain.usecase.GenerateGeminiResponseUseCase
import com.throughbit.domain.usecase.GetChatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ChatViewModel @Inject constructor(
    private val getChatsUseCase: GetChatsUseCase,
    private val addChatUseCase: AddChatUseCase,
    private val deleteAllChatsUseCase: DeleteAllChatsUseCase,
    private val generateGeminiResponseUseCase: GenerateGeminiResponseUseCase
) : ViewModel() {

    private val _chatList = MutableStateFlow<List<Chat>>(emptyList())
    val chatList = _chatList.asStateFlow()

    init {
        observeChats()
    }

    fun sendMessage(message: String) {
        val currentTime = System.currentTimeMillis()
        val userMessage = Chat(
            message = message,
            sender = "user",
            timestamp = currentTime
        )

        viewModelScope.launch(Dispatchers.IO) {
            addChatUseCase(userMessage)

            val geminiResponse = try {
                generateGeminiResponseUseCase(message)
            } catch (e: Exception) {
                "Oops, Gemini failed: ${e.message}"
            }

            val botReply = Chat(
                message = geminiResponse,
                sender = "assistant",
                timestamp = System.currentTimeMillis()
            )
            addChatUseCase(botReply)
        }
    }

    fun deleteAllChats() {
        viewModelScope.launch(Dispatchers.IO) {
            deleteAllChatsUseCase()
        }
    }

    private fun observeChats() {
        viewModelScope.launch(Dispatchers.IO) {
            getChatsUseCase().collect { chats ->
                _chatList.value = chats
            }
        }
    }
}

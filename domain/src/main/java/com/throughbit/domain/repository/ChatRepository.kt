package com.throughbit.domain.repository

import com.throughbit.domain.entity.Chat
import kotlinx.coroutines.flow.Flow

interface ChatRepository {

    suspend fun addChat(chat: Chat)

    suspend fun getAllChats(): Flow<List<Chat>>

    suspend fun deleteAllChats()
}
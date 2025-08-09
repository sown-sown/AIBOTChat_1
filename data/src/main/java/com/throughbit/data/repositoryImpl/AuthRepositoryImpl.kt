package com.throughbit.data.repositoryImpl

import com.throughbit.data.local.ChatDao
import com.throughbit.data.mapper.toDomain
import com.throughbit.data.mapper.toEntity
import com.throughbit.domain.entity.Chat
import com.throughbit.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val chatDao: ChatDao
) : ChatRepository {

    override suspend fun addChat(chat: Chat) {
        chatDao.insertChat(chat.toEntity())
    }

    override suspend fun getAllChats(): Flow<List<Chat>> {
        return chatDao.getAllChats().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun deleteAllChats() {
        chatDao.deleteAllChats()
    }
}
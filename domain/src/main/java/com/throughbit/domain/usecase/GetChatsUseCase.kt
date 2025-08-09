package com.throughbit.domain.usecase

import com.throughbit.domain.entity.Chat
import com.throughbit.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChatsUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(): Flow<List<Chat>> {
        return repository.getAllChats()
    }
}
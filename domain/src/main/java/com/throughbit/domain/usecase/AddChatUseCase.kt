package com.throughbit.domain.usecase

import com.throughbit.domain.entity.Chat
import com.throughbit.domain.repository.ChatRepository
import javax.inject.Inject


class AddChatUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chat: Chat) {
        repository.addChat(chat)
    }
}
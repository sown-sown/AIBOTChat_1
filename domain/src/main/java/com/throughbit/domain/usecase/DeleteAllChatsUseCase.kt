package com.throughbit.domain.usecase

import com.throughbit.domain.repository.ChatRepository
import javax.inject.Inject

class DeleteAllChatsUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke() {
        repository.deleteAllChats()
    }
}

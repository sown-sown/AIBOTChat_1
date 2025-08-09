package com.throughbit.aibotchat.di

import com.throughbit.domain.repository.ChatRepository
import com.throughbit.domain.usecase.AddChatUseCase
import com.throughbit.domain.usecase.DeleteAllChatsUseCase
import com.throughbit.domain.usecase.GenerateGeminiResponseUseCase
import com.throughbit.domain.usecase.GetChatsUseCase
import com.throughbit.domain.repository.GeminiRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideAddChatUseCase(repository: ChatRepository): AddChatUseCase {
        return AddChatUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetChatsUseCase(repository: ChatRepository): GetChatsUseCase {
        return GetChatsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteAllChatsUseCase(repository: ChatRepository): DeleteAllChatsUseCase {
        return DeleteAllChatsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGenerateGeminiResponseUseCase(repository: GeminiRepository): GenerateGeminiResponseUseCase {
        return GenerateGeminiResponseUseCase(repository)
    }
}

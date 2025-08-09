package com.throughbit.aibotchat.di

import com.throughbit.domain.repository.GeminiRepository
import com.throughbit.data.repositoryImpl.GeminiRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GeminiModule {

    @Provides
    @Singleton
    fun provideGeminiRepository(
        client: OkHttpClient
    ): GeminiRepository = GeminiRepositoryImpl(client)
}

package com.throughbit.domain.repository

interface GeminiRepository {
    suspend fun getGeminiReply(prompt: String): String
}
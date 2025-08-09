package com.throughbit.domain.entity

data class Chat(
    val id: Int = 0,
    val message: String,
    val sender: String, // "user" or "assistant"
    val timestamp: Long
)
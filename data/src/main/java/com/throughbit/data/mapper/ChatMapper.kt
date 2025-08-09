package com.throughbit.data.mapper

import com.throughbit.data.local.ChatEntity
import com.throughbit.domain.entity.Chat

fun ChatEntity.toDomain(): Chat {
    return Chat(
        id = id,
        message = message,
        sender = sender,
        timestamp = timestamp
    )
}

fun Chat.toEntity(): ChatEntity {
    return ChatEntity(
        id = id,
        message = message,
        sender = sender,
        timestamp = timestamp
    )
}
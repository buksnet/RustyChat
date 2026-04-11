package com.buksnet.rustychat.models

import kotlinx.serialization.Serializable

@Serializable
data class ChatOption(
    val chat_id: Int,
    val title: String,
    val last_message_author: String?,
    val chat_created_at: String,
    val last_message: String?,
    val message_created_at: String?,
)

@Serializable
data class Message(
    val id: Int,
    val chat_id: Int,
    val author_id: Int,
    val author: String,
    val content: String,
    val is_edited: Boolean,
    val time_created: String,
)

@Serializable
data class SendMessageRequest(
    val author: Int,
    val chat_id: Int,
    val content: String,
    val token: String?
)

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
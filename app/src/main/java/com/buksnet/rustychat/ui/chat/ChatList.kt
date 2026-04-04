package com.buksnet.rustychat.ui.chat

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.buksnet.rustychat.interfaces.ChatViewModel
import formatToTime

@Composable
fun DrawChatList(navController: NavController, chatViewModel: ChatViewModel) {
    val chats by chatViewModel.chats.collectAsState()

    LazyColumn {
        items(chats) { chat ->
            ListItem(
                headlineContent = {
                    Column {
                        Row (
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = chat.title,
                                style = TextStyle(
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Text(
                                text = formatToTime(chat.message_created_at?:chat.chat_created_at),
                                style = TextStyle(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.W200
                                )
                            )
                        }
                        Spacer(Modifier.height(5.dp))
                        Row {
                            Text(
                                text = (chat.last_message_author ?: "Ошибка") + ":",
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.W200
                                ),
                                modifier = Modifier.padding(horizontal = 1.dp)

                            )
                            Text(
                                text = chat.last_message?:"Этот диалог пуст...",
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.W100
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )

                        }
                    }
                },
                modifier = Modifier
                    .height(75.dp)
                    .clickable {
                        navController.navigate("chat_screen")
                    },
                leadingContent = {
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        Icons.Filled.AccountCircle,
                        contentDescription = "Иконка профиля",
                        modifier = Modifier.size(40.dp)
                    )
                },
            )
            HorizontalDivider()
        }
    }
}
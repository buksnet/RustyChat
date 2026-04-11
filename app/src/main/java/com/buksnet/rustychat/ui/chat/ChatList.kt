package com.buksnet.rustychat.ui.chat

import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.buksnet.rustychat.interfaces.ChatViewModel
import com.buksnet.rustychat.utils.formatToTimeChatList

@Composable
fun DrawChatList(navController: NavController, chatViewModel: ChatViewModel) {
    val chats by chatViewModel.chats.collectAsState()
    val context = LocalContext.current

    var backPressedTime = 0L

    // Обработка системных сигналов
    BackHandler {
        if (System.currentTimeMillis() - backPressedTime > 2500) {
            backPressedTime = System.currentTimeMillis()
            Toast.makeText(
                context,
                "Нажмите ещё раз, чтобы выйти из приложения",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            (context as? Activity)?.finish()
        }
    }

    LazyColumn {
        items(chats) { chat ->
            ListItem(
                headlineContent = {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = chat.title,
                                style = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.7f),
                                shadowElevation = 0.dp,
                            ) {
                                Text(
                                    text = formatToTimeChatList(chat.message_created_at ?: chat.chat_created_at),
                                    style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W200),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(5.dp))
                        Row {
                            Text(
                                text = (chat.last_message_author ?: "Ошибка") + ":",
                                style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W200)
                            )
                            Text(
                                text = chat.last_message ?: "Этот диалог пуст...",
                                style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.W100),
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                },
                modifier = Modifier
                    .height(75.dp)
                    .clickable {
                        navController.navigate("chat_screen/${chat.chat_id}")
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
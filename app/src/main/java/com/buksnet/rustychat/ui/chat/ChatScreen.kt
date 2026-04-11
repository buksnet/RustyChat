package com.buksnet.rustychat.ui.chat

import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.getSystemService
import androidx.navigation.NavController
import com.buksnet.rustychat.interfaces.ChatViewModel

@Composable
fun DrawChatScreen(
    navController: NavController,
    chatViewModel: ChatViewModel,
    userID: Int = 2,
    chatID: Int
) {
    chatViewModel.loadMessages(2, chatID)

    val messages by chatViewModel.messages.collectAsState()
    val context = LocalContext.current
    val vibrator = context.getSystemService<Vibrator>()


    var msg by remember { mutableStateOf("") }

    Column {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            shadowElevation = 4.dp

        )
        {}
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(0.96f),
            ) {
                itemsIndexed(messages.sortedBy { message -> message.id }) { index, message ->
                    val previousMessage = messages.reversed().getOrNull(index + 1)
                    val showAuthor = previousMessage?.author_id == message.author_id

                    MessageBubble(
                        message = message,
                        userId = userID,
                        showAuthor = showAuthor,
                    )
                }
            }
        }
    }
    Row(
        verticalAlignment = Alignment.Bottom,
        modifier = Modifier
            .height(50.dp)
            .fillMaxWidth()
            .heightIn(50.dp)
            .padding(5.dp)
    ) {
        OutlinedTextField(
            value = msg,
            onValueChange = {
                msg = it
            },
            shape = RoundedCornerShape(24.dp),
            placeholder = {
                Text(
                    text = "Введите сообщение",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Visible
                )
            },
            modifier = Modifier
                .weight(1f)
                .heightIn(max = 50.dp),
            singleLine = true,
        )
        Spacer(
            modifier = Modifier
                .width(10.dp)
        )
        Box {
            Button(
                onClick = {
                    chatViewModel.sendMessage(userID, chatID, msg)
                    vibrator?.vibrate(
                        VibrationEffect.createOneShot(
                            50,
                            VibrationEffect.DEFAULT_AMPLITUDE

                        )
                    )
                },
                shape = CircleShape,
                modifier = Modifier
                    .size(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {

            }
            Icon(
                Icons.AutoMirrored.Filled.Send,
                contentDescription = "Отправить",
                modifier = Modifier
                    .size(30.dp)
                    .align(Alignment.Center)
                    .padding(start = 2.dp)
            )
        }
    }
    // TODO: Добавить прогрузку при скролле для больших диалогов
    // TODO: Блоки с датами
}
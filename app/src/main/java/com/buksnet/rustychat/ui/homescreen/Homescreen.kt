package com.buksnet.rustychat.ui.homescreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.buksnet.rustychat.interfaces.ApiClient
import com.buksnet.rustychat.interfaces.ChatViewModel

@Composable
fun DrawServerIpInput(navController: NavController, chatViewModel: ChatViewModel) {
    var text by remember { mutableStateOf("http://url.ru/") }
    var hasError by remember { mutableStateOf(false) }

    val error by chatViewModel.error.collectAsState()
    val connected by chatViewModel.connected.collectAsState()

    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Введите адрес сервера",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth(0.9f)
            )

            Spacer(modifier = Modifier.height(15.dp))
            TextField(
                modifier = Modifier.fillMaxWidth(0.9f),
                value = text,
                onValueChange = {
                    hasError = false
                    text = it
                },
                label = { Text("IP либо доменное имя сервера") }
            )
            if (hasError) {
                Text(
                    text = "$text не является корректным адресом сервера!" +
                            "\nПроверьте корректность введённых данных!",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .padding(start = 16.dp, top = 8.dp)
                        .fillMaxWidth(0.95f)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    ApiClient.init(text) // Передаём введённый URL в обработчик API-запросов
                    chatViewModel.updateApi()
                    chatViewModel.loadChats(userId = 2) // TODO: Добавить экран входа
                },
                shape = CircleShape,
                modifier = Modifier.size(80.dp),
            ) {
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = "Подключиться",
                    modifier = Modifier.size(60.dp)
                )
            }
        }
        LaunchedEffect(connected) {
            if (connected) navController.navigate("chat_list")
        }

        LaunchedEffect(error) {
            if (error != null) {
                hasError = true
            }
        }
    }
}

package com.buksnet.rustychat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.buksnet.rustychat.interfaces.ApiClient
import com.buksnet.rustychat.interfaces.ChatViewModel
import com.buksnet.rustychat.ui.chat.DrawChatList
import com.buksnet.rustychat.ui.chat.DrawChatScreen
import com.buksnet.rustychat.ui.homescreen.DrawServerIpInput
import com.buksnet.rustychat.ui.theme.RustyChatTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ApiClient.init()
        enableEdgeToEdge()
        setContent {
            RustyChatTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            MaterialTheme.colorScheme.background
                        )
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        val chatViewModel = ChatViewModel()

                        val navController = rememberNavController()
                        NavHost(navController = navController, startDestination = "server_input") {
                            composable("server_input") {
                                DrawServerIpInput(navController, chatViewModel)
                            }
                            composable("chat_list") {
                                DrawChatList(navController, chatViewModel)
                            }
                            composable(
                                "chat_screen/{chatID}",
                                arguments = listOf(navArgument("chatID") { type = NavType.IntType })
                            ) { backStackEntry ->
                                val chatID = backStackEntry.arguments?.getInt("chatID") ?: return@composable
                                DrawChatScreen(
                                    navController = navController,
                                    chatViewModel = chatViewModel,
                                    chatID = chatID
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
package com.buksnet.rustychat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.buksnet.rustychat.ui.homescreen.DrawServerIpInput
import com.buksnet.rustychat.ui.theme.RustyChatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RustyChatTheme {
                DrawServerIpInput()
            }
        }
    }
}

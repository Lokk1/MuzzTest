package org.alevshuk.muzztest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.alevshuk.muzztest.ui.chat.ChatScreen
import org.alevshuk.muzztest.ui.theme.ChatTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChatTestTheme {
                ChatScreen()
            }
        }
    }
}
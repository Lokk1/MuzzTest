package org.alevshuk.muzztest.ui.chat

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import org.alevshuk.muzztest.ui.chat.components.ChatInputBar
import org.alevshuk.muzztest.ui.chat.components.ChatToolbar
import org.alevshuk.muzztest.ui.theme.ChatTestTheme

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = { ChatToolbar() },
        bottomBar = { ChatInputBar() },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .pointerInput(Unit) {
                    detectTapGestures { focusManager.clearFocus() }
                },
        ) {}
    }
}

@Preview
@Composable
private fun ChatScreenPreview() {
    ChatTestTheme {
        ChatScreen()
    }
}

package org.alevshuk.muzztest.ui.chat

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.alevshuk.muzztest.ui.chat.components.ChatInputBar
import org.alevshuk.muzztest.ui.chat.components.ChatToolbar
import org.alevshuk.muzztest.ui.chat.components.MessageBubble
import org.alevshuk.muzztest.ui.chat.components.TimeHeader
import org.alevshuk.muzztest.ui.chat.model.ChatItemUi
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.alevshuk.muzztest.ui.chat.model.TimeHeaderUi
import org.alevshuk.muzztest.ui.chat.model.mockChatItems
import org.alevshuk.muzztest.ui.theme.ChatTestTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    ChatContent(
        modifier = modifier,
        state = state
    )
}

@Composable
private fun ChatContent(
    modifier: Modifier = Modifier,
    state: ChatUiState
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
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                items = state.items,
                key = ChatItemUi::key,
                contentType = { it::class },
            ) { item ->
                when (item) {
                    is MessageUi -> MessageBubble(message = item)
                    is TimeHeaderUi -> TimeHeader(header = item)
                }
            }
        }
    }
}

@Preview
@Composable
private fun ChatScreenPreview() {
    ChatTestTheme {
        ChatContent(
            state = ChatUiState(
                items = mockChatItems
            )
        )
    }
}

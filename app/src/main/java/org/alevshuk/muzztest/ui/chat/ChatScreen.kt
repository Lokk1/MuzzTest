package org.alevshuk.muzztest.ui.chat

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.alevshuk.muzztest.ui.chat.mock.mockMessages
import org.alevshuk.muzztest.ui.chat.components.ChatInputBar
import org.alevshuk.muzztest.ui.chat.components.ChatToolbar
import org.alevshuk.muzztest.ui.chat.components.MessageBubble
import org.alevshuk.muzztest.ui.chat.components.TimeHeader
import org.alevshuk.muzztest.ui.chat.mapper.toUi
import org.alevshuk.muzztest.ui.chat.model.ChatItemUi
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.alevshuk.muzztest.ui.chat.model.TimeHeaderUi
import org.alevshuk.muzztest.ui.theme.ChatTestTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    ChatContent(
        state = state,
        onSendMessage = viewModel::onSendMessage,
        onToggleSender = viewModel::onToggleSender
    )
}

@Composable
private fun ChatContent(
    modifier: Modifier = Modifier,
    state: ChatUiState,
    onSendMessage: (String) -> Unit = {},
    onToggleSender: () -> Unit= {}
) {
    val focusManager = LocalFocusManager.current
    val listState = rememberLazyListState()

    LaunchedEffect(state.items.firstOrNull()?.key) {
        if (state.items.isNotEmpty()) {
            listState.animateScrollToItem(0)
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = {
            ChatToolbar(
                isSendingAsCompanion = state.isSendingAsCompanion,
                onToggleSender = onToggleSender
            )
        },
        bottomBar = {
            ChatInputBar(
                onSend = onSendMessage
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .pointerInput(Unit) {
                    detectTapGestures { focusManager.clearFocus() }
                },
            state = listState,
            contentPadding = PaddingValues(16.dp),
            reverseLayout = true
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
                items = mockMessages().toUi()
            )
        )
    }
}

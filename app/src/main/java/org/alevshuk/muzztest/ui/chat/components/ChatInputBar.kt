package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import org.alevshuk.muzztest.R
import org.alevshuk.muzztest.ui.theme.ChatIconGrey
import org.alevshuk.muzztest.ui.theme.ChatPink
import org.alevshuk.muzztest.ui.theme.ChatTextPrimary

private val ControlSize = 44.dp

@Composable
fun ChatInputBar(
    modifier: Modifier = Modifier,
    onSend: (String) -> Unit
) {
    val state = rememberTextFieldState()

    Surface(
        modifier = modifier.dropShadow(
            shape = RectangleShape,
            shadow = Shadow(
                radius = 8.dp,
                color = Color.Black.copy(alpha = 0.15f),
                offset = DpOffset(x = 0.dp, y = (-2).dp),
            ),
        ),
        color = Color.White,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            ChatInputField(
                state = state,
                modifier = Modifier.weight(1f),
            )
            ChatSendButton(
                enabled = state.text.isNotBlank(),
                onClick = {
                    onSend(state.text.trim().toString())
                    state.clearText()
                },
            )
        }
    }
}

@Composable
private fun ChatInputField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    BasicTextField(
        modifier = modifier,
        state = state,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = ChatTextPrimary),
        lineLimits = TextFieldLineLimits.MultiLine(maxHeightInLines = 4),
        cursorBrush = SolidColor(ChatPink),
        interactionSource = interactionSource,
        decorator = { innerTextField ->
            Box(
                modifier = Modifier
                    .heightIn(min = ControlSize)
                    .border(
                        width = 1.dp,
                        color = if (isFocused) ChatPink else ChatIconGrey,
                        shape = RoundedCornerShape(ControlSize / 2),
                    )
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                innerTextField()
            }
        }
    )
}

@Composable
private fun ChatSendButton(
    enabled: Boolean,
    onClick: () -> Unit
) {
    FilledIconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.size(ControlSize),
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = ChatPink,
            contentColor = Color.White,
            disabledContainerColor = ChatPink.copy(alpha = 0.5f),
            disabledContentColor = Color.White,
        ),
    ) {
        Icon(
            modifier = Modifier.size(20.dp),
            painter = painterResource(R.drawable.ic_send),
            contentDescription = stringResource(R.string.chat_send),
        )
    }
}

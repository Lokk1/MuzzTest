package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.alevshuk.muzztest.R
import org.alevshuk.muzztest.ui.chat.model.MessageType
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.alevshuk.muzztest.ui.theme.ChatPink
import org.alevshuk.muzztest.ui.theme.ChatReadTick
import org.alevshuk.muzztest.ui.theme.ChatReceivedBubble
import org.alevshuk.muzztest.ui.theme.ChatTestTheme
import org.alevshuk.muzztest.ui.theme.ChatTextPrimary

private const val BubbleMaxWidthFraction = 0.8f
private val BubbleCornerRadius = 20.dp
private val DefaultSpacing = 8.dp
private val GroupedSpacing = 2.dp

private data class BubbleStyle(
    val alignment: Alignment.Horizontal,
    val containerColor: Color,
    val contentColor: Color,
    val shape: Shape,
    val showReadStatus: Boolean,
)

private val OutgoingStyle = BubbleStyle(
    alignment = Alignment.End,
    containerColor = ChatPink,
    contentColor = Color.White,
    shape = RoundedCornerShape(
        topStart = BubbleCornerRadius,
        topEnd = BubbleCornerRadius,
        bottomEnd = 0.dp,
        bottomStart = BubbleCornerRadius,
    ),
    showReadStatus = true,
)

private val IncomingStyle = BubbleStyle(
    alignment = Alignment.Start,
    containerColor = ChatReceivedBubble,
    contentColor = ChatTextPrimary,
    shape = RoundedCornerShape(BubbleCornerRadius),
    showReadStatus = false,
)

private val MessageType.style: BubbleStyle
    get() = when (this) {
        MessageType.Outgoing -> OutgoingStyle
        MessageType.Incoming -> IncomingStyle
    }

@Composable
fun MessageBubble(
    modifier: Modifier = Modifier,
    message: MessageUi
) {
    val style = message.type.style

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = if (message.isGroupedWithNext) GroupedSpacing else DefaultSpacing),
        horizontalAlignment = style.alignment,
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(BubbleMaxWidthFraction)
                .wrapContentWidth(style.alignment),
            shape = style.shape,
            color = style.containerColor,
            contentColor = style.contentColor,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.Bottom,
            ) {
                Text(
                    modifier = Modifier.weight(1f, fill = false),
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                )
                if (style.showReadStatus) {
                    ReadStatusIcon(isRead = message.isRead)
                }
            }
        }
    }
}

@Composable
private fun ReadStatusIcon(
    isRead: Boolean
) {
    AnimatedContent(
        targetState = isRead,
        transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.5f)) togetherWith fadeOut() },
        label = "readStatus",
    ) { read ->
        Icon(
            modifier = Modifier.size(14.dp),
            painter = painterResource(if (read) R.drawable.ic_done_all else R.drawable.ic_check),
            contentDescription = stringResource(if (read) R.string.chat_message_read else R.string.chat_message_sent),
            tint = if (read) ChatReadTick else Color.White.copy(alpha = 0.7f),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MessageBubblePreview() {
    ChatTestTheme {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            MessageBubble(
                message = MessageUi(
                    id = 1,
                    text = "Ok cool!",
                    type = MessageType.Incoming,
                    isRead = true,
                    isGroupedWithNext = false
                )
            )
            MessageBubble(
                message = MessageUi(
                    id = 2,
                    text = "What are you up to today?",
                    type = MessageType.Outgoing,
                    isRead = true,
                    isGroupedWithNext = true
                )
            )
            MessageBubble(
                message = MessageUi(
                    id = 3,
                    text = "Does 7pm work for you? I've got to go pick up my little brother first from a party",
                    type = MessageType.Outgoing,
                    isRead = false,
                    isGroupedWithNext = false
                )
            )
        }
    }
}

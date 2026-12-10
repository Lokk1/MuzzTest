package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.alevshuk.muzztest.R
import org.alevshuk.muzztest.ui.chat.model.MessageType
import org.alevshuk.muzztest.ui.chat.model.MessageUi
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MessageBubbleTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private val sentLabel = context.getString(R.string.chat_message_sent)

    private val readLabel = context.getString(R.string.chat_message_read)

    private fun message(type: MessageType, isRead: Boolean) = MessageUi(
        id = 1,
        text = "Hello",
        type = type,
        isRead = isRead,
        isGroupedWithNext = false
    )

    @Test
    fun tickSwitchesFromSentToReadWhenMessageIsRead() {
        var isRead by mutableStateOf(false)
        composeRule.setContent {
            MessageBubble(message = message(MessageType.Outgoing, isRead))
        }

        composeRule.onNodeWithContentDescription(sentLabel).assertIsDisplayed()

        isRead = true

        composeRule.onNodeWithContentDescription(readLabel).assertIsDisplayed()
        composeRule.onNodeWithContentDescription(sentLabel).assertDoesNotExist()
    }

    @Test
    fun incomingMessageHasNoTick() {
        composeRule.setContent {
            MessageBubble(message = message(MessageType.Incoming, isRead = true))
        }

        composeRule.onNodeWithContentDescription(readLabel).assertDoesNotExist()
        composeRule.onNodeWithContentDescription(sentLabel).assertDoesNotExist()
    }
}

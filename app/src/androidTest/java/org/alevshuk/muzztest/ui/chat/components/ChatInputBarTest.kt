package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.alevshuk.muzztest.R
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ChatInputBarTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val sendLabel = InstrumentationRegistry.getInstrumentation().targetContext.getString(R.string.chat_send)

    private val sent = mutableListOf<String>()

    private fun setContent() = composeRule.setContent {
        ChatInputBar(onSend = { sent += it })
    }

    @Test
    fun sendButtonIsDisabledForBlankInput() {
        setContent()

        composeRule.onNodeWithContentDescription(sendLabel).assertIsNotEnabled()

        composeRule.onNode(hasSetTextAction()).performTextInput("   ")

        composeRule.onNodeWithContentDescription(sendLabel).assertIsNotEnabled()
    }

    @Test
    fun sendTrimsTextAndClearsInput() {
        setContent()

        composeRule.onNode(hasSetTextAction()).performTextInput("  Hi  ")
        composeRule.onNodeWithContentDescription(sendLabel).assertIsEnabled().performClick()

        assertEquals(listOf("Hi"), sent)
        composeRule.onNode(hasSetTextAction()).assertTextEquals("")
    }
}

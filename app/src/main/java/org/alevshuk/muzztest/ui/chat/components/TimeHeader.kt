package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.alevshuk.muzztest.ui.chat.model.TimeHeaderUi
import org.alevshuk.muzztest.ui.theme.ChatSecondaryText
import org.alevshuk.muzztest.ui.theme.ChatTestTheme

@Composable
fun TimeHeader(
    modifier: Modifier = Modifier,
    header: TimeHeaderUi
) {
    Text(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 12.dp),
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                append(header.day)
            }
            append(" ")
            append(header.time)
        },
        style = MaterialTheme.typography.labelMedium,
        color = ChatSecondaryText,
        textAlign = TextAlign.Center,
    )
}

@Preview(showBackground = true)
@Composable
private fun TimeHeaderPreview() {
    ChatTestTheme {
        TimeHeader(
            header = TimeHeaderUi(
                messageId = 1,
                day = "Thursday",
                time = "11:59"
            )
        )
    }
}

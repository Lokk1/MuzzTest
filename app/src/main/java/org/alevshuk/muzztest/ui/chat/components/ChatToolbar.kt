package org.alevshuk.muzztest.ui.chat.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.alevshuk.muzztest.R
import org.alevshuk.muzztest.ui.theme.ChatIconGrey
import org.alevshuk.muzztest.ui.theme.ChatPink
import org.alevshuk.muzztest.ui.theme.ChatSecondaryText
import org.alevshuk.muzztest.ui.theme.ChatTextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatToolbar(
    modifier: Modifier = Modifier,
    isSendingAsCompanion: Boolean,
    onToggleSender: () -> Unit
) {
    Surface(
        modifier = modifier,
        shadowElevation = 4.dp,
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White),
            title = {
                Row(
                    modifier = Modifier.clickable(onClick = onToggleSender),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_account_circle),
                        contentDescription = stringResource(R.string.chat_user_photo),
                        tint = ChatPink,
                        modifier = Modifier.size(40.dp),
                    )
                    Column {
                        Text(
                            text = stringResource(R.string.chat_user_name),
                            color = ChatTextPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = stringResource(
                                R.string.chat_sending_as,
                                stringResource(if (isSendingAsCompanion) R.string.chat_user_name else R.string.chat_you)
                            ),
                            color = ChatSecondaryText,
                            style = MaterialTheme.typography.labelSmall,
                        )
                    }
                }
            },
            actions = {
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_more_horiz),
                        contentDescription = stringResource(R.string.chat_more_options),
                        tint = ChatIconGrey,
                    )
                }
            }
        )
    }
}

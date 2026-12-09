package org.alevshuk.muzztest.ui.chat.model

import kotlinx.collections.immutable.persistentListOf

val mockChatItems = persistentListOf(
    MessageUi(1, "Wowsa sounds fun", MessageType.Incoming, isRead = true),
    TimeHeaderUi(day = "Thursday", time = "11:59"),
    MessageUi(2, "Yeh for sure that works. What time do you think?", MessageType.Incoming, isRead = true),
    MessageUi(3, "Does 7pm work for you? I've got to go pick up my little brother first from a party", MessageType.Outgoing, isRead = true),
    MessageUi(4, "Ok cool!", MessageType.Incoming, isRead = true),
    MessageUi(5, "What are you up to today?", MessageType.Outgoing, isRead = true),
    MessageUi(6, "Nothing much", MessageType.Incoming, isRead = true),
    MessageUi(7, "Actually just about to go shopping, got any recommendations for a good shoe shop? I'm a fashion disaster", MessageType.Incoming, isRead = true),
    MessageUi(8, "The last one went on for hours", MessageType.Incoming, isRead = true),
    TimeHeaderUi(day = "Today", time = "10:02"),
    MessageUi(9, "Hey, Sara looks great", MessageType.Outgoing, isRead = false),
)

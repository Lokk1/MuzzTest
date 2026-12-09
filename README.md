# MuzzTest

A chat screen between two fixed users, "You" and Sarah, built for the Muzz Android exercise.

## Switching the sender

Tap the avatar or name in the toolbar to switch who sends the next message. The subtitle under the name
shows the current sender: "Sending as You" or "Sending as Sarah". Messages sent as You appear on the
right, messages sent as Sarah appear on the left.

## Read ticks

- Outgoing messages show a single tick while they are unread.
- When a message from the other user is added, all unread messages of the opposite author are
  marked as read, and their tick changes to a double tick with a fade and scale animation.
- Example: send a message as You, switch to Sarah and send a reply, and your messages become read.
- Marking as read and inserting the new message happen in one database transaction, so the list
  updates once.

## Differences from the mockup

The toolbar has no back arrow. The app has a single screen, so there is nowhere to go back to.

The toolbar shows a placeholder icon instead of Sarah's photo. The contact is fixed, so their name
and avatar live in app resources rather than in the database. In a real app the contact (name and
photo URL) would come from a profile repository, and the photo would be loaded with an image
library such as Coil, with this icon as the placeholder while loading and on error.

## Architecture

The app is a single activity with three layers:

- **ui**: `ChatScreen` (Compose) and `ChatViewModel`. The view model combines the message flow with
  the current sender into `ChatUiState`. `List<Message>.toUi()` turns messages into list items and
  adds time headers and grouping.
- **domain**: the `Message` model and the `ChatRepository` interface.
- **data**: `ChatRepositoryImpl` on top of Room (`ChatDatabase`, `MessageDao`, `MessageEntity`),
  plus mappers between entities and domain models. On first launch `PrepopulateCallback` fills the
  database with a sample conversation.

The DAO returns a `Flow`, so any change in the database reaches the screen without manual refresh.
The list uses `reverseLayout`, so the newest message stays at the bottom.

### Stack

- Kotlin, Jetpack Compose, Material 3
- Room for storage, Kotlin Flow for observing data
- Koin with KSP annotations for dependency injection
- kotlinx.collections.immutable for stable Compose state
- JUnit 4 for unit tests

## Comments

The code has almost no comments on purpose. The classes are small and the names describe what they
do, so comments would mostly repeat the code. The one non-obvious part, the list item mapping in
`ui/chat/mapper/Mapper.kt`, has a KDoc with the sectioning and grouping rules.

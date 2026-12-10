# MuzzTest

A chat screen between two fixed users, "You" and Sarah, built for the Muzz Android exercise.

## Running

Open the project in Android Studio and run the `app` configuration, or run `./gradlew installDebug`.
Minimum SDK is 26, target SDK is 36.

On first launch the database is filled with a sample conversation, so the screen is not empty.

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

## Assumptions

- **Sections.** A time header is shown above the first message and above any message sent more than
  one hour after the previous one. A gap of exactly one hour does not start a new section.
- **Grouping.** A message gets the small spacing when the next message is from the same author and was
  sent less than 20 seconds later. A gap of exactly 20 seconds is not grouped.
- **Header format.** `{day} {time}` uses the full day name and 24-hour time, for example
  "Thursday 11:59", in the device time zone and language.
- **Timestamps.** A message gets the device time at the moment it is sent. The list is ordered by
  that time, newest at the bottom; messages with the same time keep their insertion order.
- **Input.** Blank messages cannot be sent. Text is trimmed before sending and the field is cleared.
- **Scrolling.** When a new message arrives, the list scrolls to it. Tapping the list hides the keyboard.
- **Sample data.** The sample conversation is inserted only when the database is created. Its times
  are relative to that moment, so it always shows older sections and a recent one.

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
- JUnit 4, kotlinx-coroutines-test and Compose UI tests

## Tests

Unit tests run on the JVM:

```
./gradlew testDebugUnitTest
```

They cover the list item mapping (sections, grouping, header format), the entity mappers, the
repository and `ChatViewModel` (sending and switching the sender).

Instrumented tests need a device or emulator:

```
./gradlew connectedDebugAndroidTest
```

They cover `MessageDao` on an in-memory Room database (ordering, marking as read), the sample data
callback, and Compose UI tests for the input bar and the read ticks. Note that this Gradle task
uninstalls the app after the run, which deletes its data.

## Limitations

- The header shows only the day name, so for messages older than a week the day is ambiguous.
- The read status is simplified: a reply marks messages as read. There is no "delivered" state.
- The whole conversation is loaded and mapped on every change, on the main thread. This is fine for a
  local chat of this size, but not for a long history.
- The screen uses fixed light colors, so there is no dark theme.
- The contact's name and avatar are fixed resources.

## With more time

- Store the contact in the database and load the photo with Coil.
- Show "Today", "Yesterday" or a full date in headers for older messages.
- Use Paging 3 for long histories and move the list mapping off the main thread.
- Add a dark theme based on the existing color tokens.
- Add screenshot tests for the message bubbles and the toolbar.

## Comments

The code has almost no comments on purpose. The classes are small and the names describe what they
do, so comments would mostly repeat the code. The one non-obvious part, the list item mapping in
`ui/chat/mapper/Mapper.kt`, has a KDoc with the sectioning and grouping rules.

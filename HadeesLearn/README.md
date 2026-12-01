# Hadees Learn

An offline-first Android app for reading **74 selected hadith entries** with Arabic text, Urdu translation, concise Urdu tashree/learning notes and a direct source link for each entry.

## Features

- Welcome, local demo registration, login, password recovery and profile/logout flow.
- Offline hadith catalogue bundled in `app/src/main/assets/hadith.json`.
- 74 entries covering belief, worship, character, family, social responsibility, trade and spiritual development.
- Arabic matn, Urdu meaning, Urdu tashree and source reference on every detail screen.
- Previous/next navigation, reading-position memory and offline access.
- Noto Naskh Arabic and Noto Nastaliq Urdu fonts with light/dark themes.
- Source links use Sunnah.com references. The app shows a selected matn/learning note; users should open the source for the complete narration, chain, context and scholarly study.

## Run in Android Studio

1. Open this folder in Android Studio and let Gradle sync.
2. Use an Android 14/API 34+ emulator or a USB-connected Android device.
3. Run the `app` configuration.
4. Tap **Continue to login**, create a local demo account, then open **Hadith library**.

The account is local-only. No email is sent and no online backend is required.

## Data format

Each JSON entry contains `number`, `book`, `topic`, `arabic`, `urdu_translation`, `urdu_explanation`, `source_title`, `source_url` and `source_note`. The Urdu explanations are short educational notes, not formal sharh or fatwas.

## Important content note

Hadith numbering can differ between editions and websites. References in this app follow the linked Sunnah.com collection pages. Arabic entries added for the expanded library are selected matn excerpts; consult the source page for the complete narration and context. For formal religious guidance, consult a qualified scholar.

## Project details

- Native Android app: Java and XML.
- Application ID: `com.example.hadeeslearn`.
- Target SDK: 34; minimum supported SDK: 24.
- Dataset size: 74 entries.

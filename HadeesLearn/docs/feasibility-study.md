# Feasibility Study — Hadees Learn

**Project idea:** An offline Android learning app containing 74 selected hadith entries with Arabic matn, Urdu meaning, concise Urdu tashree and source links. **Platform:** Android 7.0+, Java + XML. **Scope:** Educational reading prototype; it is not a fatwa or medical/legal authority.

## Features / functional requirements

| Area | Requirement |
|---|---|
| Access | Welcome, local registration, login, forgot-password and reset-password screens. |
| Library | Show 74 hadith cards, number/topic/reference and last-read position. |
| Detail | Show selected Arabic matn, Urdu translation, Urdu tashree, source note and clickable reference. |
| Learning | Previous/next navigation, offline reading, Arabic/Urdu fonts and readable RTL layout. |
| Account | Profile, local demo account and logout. |
| Quality | Light/dark themes, validation, explicit Intents, XML layouts and accessible controls. |

## Resources / technology stack

| Resource | Use |
|---|---|
| Android Studio + Gradle | IDE, dependency management, APK build and emulator testing. |
| Java + XML, Android SDK 34, min SDK 24 | Native implementation and broad Android compatibility. |
| AndroidX AppCompat | Activity lifecycle and compatibility support. |
| Material Components / Material 3 | Cards, buttons, text fields and consistent UI. |
| Bundled JSON asset | Offline dataset with source metadata; no backend required. |
| Noto Naskh Arabic + Noto Nastaliq Urdu | Readable Arabic and Urdu typography; OFL license files included. |
| Sunnah.com links | Direct source pages for collection/reference verification. |
| SharedPreferences/PBKDF2 demo store | Local reading position and demo account behavior. |

## Risks and limitations

- A selected matn and short tashree can omit chain, context or scholarly differences; every entry links to its source and is labelled as an educational note.
- Hadith numbering and translations can differ by edition; users should verify against the linked collection page.
- Local authentication is not production security. A real release needs a backend, secure sessions, account recovery, encryption and privacy controls.
- JSON is suitable for a fixed prototype but not for search, bookmarks, audio, updates or large metadata; Room or a remote content pipeline would be better later.
- Source links need internet; the core reading content remains offline.
- Urdu/Arabic rendering may vary by device; fonts are bundled, but accessibility testing is still required.
- Religious content must be reviewed by qualified scholars before public publication.

## Alternative open-source resources

A modern alternative is **Kotlin + Jetpack Compose + Room + WorkManager + Ktor/Retrofit + Appwrite or Supabase**. For this Java/XML course project, the most practical open-source upgrades are **Room** for structured local storage, **WorkManager** for scheduled reminders/notifications, **Retrofit + OkHttp** for a future content API, and **Apache Lucene/SQLite FTS** for full-text search. These improve scalability but add dependencies, migration work and testing.

## Conclusion

The project is feasible as an offline educational Android prototype because the content is bundled, navigation is local and no server is required. Before publishing, conduct hadith review, copyright/licensing review for translations, accessibility testing, security hardening and source-update/versioning work.

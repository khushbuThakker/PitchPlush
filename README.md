# PitchPulse AI — Startup Idea Validator

**Validate before you build.**

PitchPulse AI is an Android application built with **Kotlin**, **Jetpack Compose (Material 3)**, **Hilt**, **Navigation Compose**, **Firebase AI Logic (Gemini)**, and **Cloud Firestore**. It helps students, entrepreneurs, and startup founders turn a 1–3 sentence pitch into a structured preliminary validation report and a Mom Test customer discovery interview checklist.

---

## 1. Architecture

```text
app/src/main/java/com/pitchpulse/ai/
├── data/
│   ├── model/        # GeminiValidationResponse, PitchBriefDto
│   ├── remote/       # GeminiDataSource, FirestorePitchDataSource
│   └── repository/   # LivePitchRepository, DemoPitchRepository, SwitchingPitchRepository
├── domain/
│   ├── model/        # PitchBrief, PitchStatus, ValidationReport, SampleIdeas
│   └── repository/   # PitchRepository interface
├── di/               # Hilt RepositoryModule & FirebaseModule
├── ui/
│   ├── components/   # Reusable Material 3 cards, gauges, severity bars, gradient CTAs
│   ├── navigation/   # PitchPulseNavGraph (Home -> Analysis -> Approval)
│   ├── screens/
│   │   ├── home/     # Pitch Input screen + HomeViewModel
│   │   ├── analysis/ # Visual Validation Report screen + AnalysisViewModel
│   │   └── approval/ # Mom Test Review & Approval screen + ApprovalViewModel
│   └── theme/        # Material 3 color palette & typography
└── util/             # DemoModeConfig, InputValidator, ValidationReportParser
```

---

## 2. Firebase & Gemini Setup (`pitchpulse-ai-202612`)

This project is pre-linked to Firebase project **`pitchpulse-ai-202612`** with Android package `com.pitchpulse.ai` (`app/google-services.json`).

### A. Enable Cloud Firestore
1. Open the [Firebase Console](https://console.firebase.google.com/project/pitchpulse-ai-202612) for `pitchpulse-ai-202612`.
2. Go to **Build → Firestore Database → Create database** (Standard / Native mode).
3. Deploy the security rules from `firestore.rules` (see Section 3 below).

### B. Enable Firebase AI Logic (Gemini)
1. In the Firebase Console, open **Build → AI Logic** (or run `npx -y firebase-tools@latest init ailogic`).
2. Enable the **Gemini Developer API** provider (no separate backend or Cloud Functions required, and no Gemini API key is stored in Android source code).
3. The app uses `Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel("gemini-3.5-flash-lite")` with structured JSON `ResponseSchema`.

### C. Configure Firebase App Check (Recommended)
`PitchPulseApplication` automatically installs:
- `DebugAppCheckProviderFactory` in `debug` builds.
- `PlayIntegrityAppCheckProviderFactory` in `release` builds.

To test live Gemini calls on an emulator or local device:
1. Run the debug build and check Logcat for `DebugAppCheckProvider: Enter this debug secret into the allow list in the Firebase Console...`.
2. Register that debug UUID in **Firebase Console → Build → App Check → Apps → Manage debug tokens**.

---

## 3. Firestore Security Rules (`firestore.rules`)

- Collection: `pitch_briefs/{briefId}`
- Enforces schema validation, bounded field lengths, allowed status transitions (`SUBMITTED` → `ANALYZING` → `COMPLETED` → `APPROVED` / `FAILED`), and denies deletes.
- **Important MVP Note:** Because this MVP does not yet include Firebase Authentication, `firestore.rules` documents why unauthenticated access is restricted to prototyping only and must be updated with `request.auth != null` and `ownerId` ownership checks before production release.

---

## 4. Demo Mode (Offline / Workshop Ready)

Toggle **Demo Mode** in the top-right pill on the Home screen:
- Bypasses Gemini and Firestore calls.
- Simulates analysis progress and returns realistic, Mom-Test-compliant validation reports for all three sample ideas as well as custom pitches.
- Supports editing, replacing, removing, and approving interview questions offline via `DemoPitchRepository` (implementing the same `PitchRepository` interface).

---

## 5. Build & Test

```bash
# Build debug APK
./gradlew assembleDebug

# Run JUnit unit tests
./gradlew testDebugUnitTest

# Run Compose UI instrumented tests (requires connected emulator/device)
./gradlew connectedDebugAndroidTest
```

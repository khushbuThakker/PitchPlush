---
name: android-architecture
description: Builds and reviews Android applications using Kotlin, Jetpack Compose, Material 3, MVVM, Repository pattern, Hilt dependency injection, Kotlin Coroutines and Flow. Use when creating Android screens, features, ViewModels, repositories, domain models, dependency injection, or tests.
---

# Android Architecture Skill

## Objective
Build maintainable, testable and production-conscious Android applications using modern Android development practices.

## Technology standards
- Kotlin as the primary language.
- Jetpack Compose for UI.
- Material 3 for design components.
- MVVM architecture.
- Repository pattern for data access.
- Hilt for dependency injection.
- Kotlin Coroutines and Flow for asynchronous operations.
- Navigation Compose for navigation.
- JUnit and Compose UI testing.

## Architecture guidelines

1. Inspect the existing project structure before making changes.
2. Follow the existing architecture and naming conventions where possible.
3. Keep UI, business logic and data access separated.
4. Composables must focus on rendering UI and forwarding user events.
5. ViewModels manage screen state and user actions.
6. Repositories abstract data sources.
7. Keep Firebase and network implementation details out of UI components.
8. Use immutable UI state and StateFlow where appropriate.
9. Use sealed classes or a clear Result type for loading, success and error states.
10. Use Hilt for dependency injection instead of manually constructing dependencies.

## Jetpack Compose guidelines
- Build reusable, small composable components.
- Prefer Material 3 components.
- Support loading, empty, success and error states.
- Use appropriate state hoisting.
- Avoid unnecessary recompositions.
- Provide previews for important screens.
- Maintain accessibility and responsive layouts.

## Coding workflow
1. Understand the requested feature.
2. Inspect related files and dependencies.
3. Explain the implementation plan before significant changes.
4. Implement the smallest maintainable solution.
5. Add or update unit tests.
6. Run the relevant build and tests.
7. Fix compilation and test failures.
8. Summarise files changed and verification results.

## Quality checklist
- No business logic inside composables.
- No direct database or Firebase access from UI.
- No hardcoded secrets or API keys.
- No unnecessary blocking operations on the main thread.
- Handle exceptions and cancellation correctly.
- Avoid duplicate implementations.
- Follow Kotlin naming conventions.
- Verify that the project builds successfully.

## PitchPulse-specific guidance
For PitchPulse, maintain the flow:
Compose UI → ViewModel → Repository → Data Sources.

Keep Gemini analysis, Firestore persistence and checklist approval behind repository interfaces.

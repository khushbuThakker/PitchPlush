---
name: firebase-integration
description: Integrates Firebase AI Logic, Gemini, Cloud Firestore and Firebase App Check into Android applications using Kotlin. Use when implementing AI features, structured Gemini responses, Firestore repositories, data persistence, Firebase configuration, or Firebase security.
---

# Firebase Integration Skill

## Objective
Implement secure, maintainable Firebase integrations in Android applications.

## Technology standards
- Firebase AI Logic Android SDK for Gemini.
- Cloud Firestore for persistence.
- Firebase App Check for app attestation.
- Kotlin Coroutines and Flow.
- Hilt for dependency injection.
- Repository pattern for data access.

## Integration guidelines

1. Inspect the existing Firebase project configuration.
2. Verify Firebase dependencies and compatible versions.
3. Use the Firebase Android BoM and current supported Firebase modules.
4. Do not introduce deprecated KTX-specific modules.
5. Never hardcode Gemini API keys or service credentials in the Android application.
6. Use Firebase AI Logic for Gemini integration.
7. Keep Firebase implementation inside data sources and repositories.
8. Handle network failures, timeouts and invalid AI responses.
9. Provide loading, success and error states.
10. Avoid blocking the main thread.

## Gemini integration

1. Create a dedicated Gemini data source.
2. Define clear prompts with explicit output requirements.
3. Request structured responses that can be mapped to Kotlin models.
4. Validate all generated content before displaying or saving it.
5. Handle malformed or incomplete responses.
6. Do not invent market statistics, competitor names or financial claims.
7. Clearly identify unverified market information as hypotheses.

## PitchPulse analysis requirements

Generate a structured startup idea analysis containing:

- Problem statement.
- Proposed solution.
- Target customer.
- Key assumptions.
- Biggest business or distribution risk.
- Preliminary market and competitor hypotheses.
- Exactly five non-leading customer discovery questions.

Questions should focus on actual customer behaviour and past experiences rather than hypothetical willingness to use a product.

## Firestore integration

Use one primary collection:

`pitch_briefs`

Suggested document fields:

- id
- pitch
- targetCustomer
- problem
- solution
- assumptions
- biggestRisk
- competitorSummary
- interviewQuestions
- status
- approved
- createdAt

Keep Firestore operations inside a dedicated data source and repository implementation.

## Human-in-the-Loop approval

- AI-generated questions must initially remain pending review.
- Allow users to edit and remove questions.
- Require explicit user action before approval.
- Save the reviewed questions to Firestore.
- Update the checklist status to APPROVED only after approval.
- Approval applies to the interview checklist, not the business viability of the startup.

## Security guidelines

- Configure Firebase App Check.
- Use appropriate Firestore security rules.
- Do not assume App Check replaces authentication or authorization.
- Never configure unrestricted production database access.
- Do not expose secrets or service credentials in source code.

## Demo and failure handling

- Support a Demo Mode using the same repository interface.
- Provide realistic sample AI responses when the AI service is unavailable in the demo.
- Do not silently present mock responses as real Gemini-generated analysis.
- Handle Firestore failures gracefully.

## Verification checklist

1. Verify Firebase configuration.
2. Verify Gemini integration.
3. Verify structured response parsing.
4. Verify Firestore save and read operations.
5. Verify checklist editing and approval.
6. Verify error and loading states.
7. Run relevant tests.
8. Confirm the project builds successfully.

## Architecture

Keep the integration flow:

ViewModel → Repository → Gemini Data Source / Firestore Data Source.

Do not introduce Firebase Cloud Functions, Genkit or a separate backend for the PitchPulse workshop MVP.

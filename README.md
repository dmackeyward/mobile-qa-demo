# Mobile QA Automation Demo

A portfolio demo showing how I structure mobile test automation for iOS and Android.

> **Note:** This is a template/portfolio sample. The tests reference a fictional "PayFlow"
> payments app — adapt the accessibility IDs, selectors, and package names to your own app.

## What's inside

| Path | What it demonstrates |
|---|---|
| `ios/LoginUITests.swift` | XCUITest — UI test structure, explicit waits, assertions |
| `android/LoginFlowTest.kt` | Espresso — view matchers, actions, assertions |
| `android/LoginScreenComposeTest.kt` | Jetpack Compose UI testing |
| `.github/workflows/mobile-tests.yml` | CI/CD running both suites on every PR |

## Skills demonstrated

- iOS UI automation (XCUITest)
- Android UI automation (Espresso + Compose Testing)
- Reliable test design (semantic accessibility IDs, arrange-act-assert, explicit waits)
- CI/CD integration (GitHub Actions)

## How to run

```bash
# iOS
xcodebuild test -scheme PayFlow -destination 'platform=iOS Simulator,name=iPhone 15'

# Android
./gradlew connectedDebugAndroidTest
```

## Test design principles I follow

1. Use **semantic accessibility IDs**, never brittle XPath or coordinates.
2. **Explicit waits** over hard-coded sleeps.
3. One behaviour per test, named `given_when_then`.
4. Tests are **independent and re-runnable**.
5. CI runs them on **every PR + nightly**.

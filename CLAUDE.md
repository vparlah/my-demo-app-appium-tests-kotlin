# CLAUDE.md

## Project

Appium tests in Kotlin for the Sauce Labs "My Demo App".
This is a take-home task for a Mobile Automation Engineer interview.

Task:
- Write a few simple test cases for the app. We choose the feature.
- Give a short overview of the planned test scenarios.
- Automate at least one test case with Appium + Kotlin. More is better.
- Other people with mobile automation experience must be able to run the code.
- Put the project in a public GitHub repo.

App sources:
- Android: https://github.com/saucelabs/my-demo-app-android
- iOS: https://github.com/saucelabs/my-demo-app-ios

We do the work step by step. Do not add more than the current step needs.

## Stack

- Kotlin 2.4, JVM 21, Gradle 9.8 (use `./gradlew`)
- ktlint 1.8 for lint and format, rules in `.editorconfig`
- Tests: Appium java-client 10.1.1, JUnit 5, AssertJ, Awaitility (Kotlin DSL)

## Commands

- `./gradlew ktlintCheck` – check code style
- `./gradlew ktlintFormat` – fix code style
- `./gradlew test` – run tests
- `./gradlew check` – run tests and ktlint

Run `./gradlew ktlintFormat` and `./gradlew check` before you say a change is done.

## Writing style

- Use ASD-STE100 Simplified Technical English in docs and comments.
- Keep text short. Write like a person, not like an AI.

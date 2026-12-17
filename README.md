# My Demo App – Appium tests (Kotlin)

Appium tests for the Sauce Labs [My Demo App](https://github.com/saucelabs/my-demo-app-android).

Work in progress.

## Requirements

- JDK 21. If you do not have it, Gradle downloads it.
- No Gradle install. The project uses the Gradle wrapper (`./gradlew`).

## Run tests

Run all tests:

```sh
./gradlew test
```

Run one test class:

```sh
./gradlew test --tests "org.example.demoapp.SetupTest"
```

Run one test. Put the name in quotes:

```sh
./gradlew test --tests "org.example.demoapp.SetupTest.await waits until the condition is true"
```

If the code did not change, Gradle skips the tests. To run them again, add `--rerun`:

```sh
./gradlew test --rerun
```

The HTML report is in `build/reports/tests/test/index.html`.

## Code checks

We use [ktlint](https://pinterest.github.io/ktlint/) for code style. It checks and formats Kotlin code. The rules are in `.editorconfig`.

Check the code style:

```sh
./gradlew ktlintCheck
```

Fix the code style:

```sh
./gradlew ktlintFormat
```

Run all checks (tests and ktlint):

```sh
./gradlew check
```

If `ktlintCheck` fails, run `ktlintFormat`. Then fix by hand the errors that it cannot fix. The report is in `build/reports/ktlint/`.

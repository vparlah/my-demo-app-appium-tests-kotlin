# My Demo App – Appium tests (Kotlin)

The Kotlin suite tests login and checkout in the Sauce Labs [My Demo App for Android](https://github.com/saucelabs/my-demo-app-android).

## Test cases

- [Login (LOGIN-01 to LOGIN-05)](doc/testcases.md#login): valid and locked users, missing fields, and a wrong password.
- [E2E-01: Guest user can purchase two products](doc/testcases.md#e2e-01-guest-user-can-purchase-two-products): sign in at checkout, verify both products and the order total, then place the order.

## Setup

The project was developed with this environment:

| Tool | Version |
| --- | --- |
| Appium | 3.9.1 |
| UiAutomator2 driver | 8.7.3 |
| Emulator | Pixel 9, API 36.1 (Android Studio) |

Other versions can work, but these versions are safer to use.

1. Install JDK 21, the Android SDK, and Appium: `npm install -g appium@3.9.1`. Use the Gradle wrapper (`./gradlew`).
2. Install the Appium Android driver once: `appium driver install uiautomator2@8.7.3`.
3. The repository includes the app under test as `apps/mda-android.apk`. It comes from the [Android releases](https://github.com/saucelabs/my-demo-app-android/releases).
4. Start an Android emulator or connect an Android device. Check that `adb devices` lists it as `device`.
   To make an emulator, open Device Manager in Android Studio and add a Pixel 9 with API 36.1.
5. Run `appium` in a separate terminal. The tests connect to `http://127.0.0.1:4723` by default.

See [config.properties](src/test/resources/config.properties) for defaults.
Set `APP_PATH` to use a different APK or `APPIUM_URL` to use a different server.

## Run tests

Run the default suite:

```sh
./gradlew test
```

Run one test class:

```sh
./gradlew test --tests "org.example.demoapp.tests.SmokeTest"
```

Run one test. Put the name in quotes:

```sh
./gradlew test --tests "org.example.demoapp.tests.SmokeTest.test app is opened"
```

If the code did not change, Gradle skips the tests. To run them again, add `--rerun`:

```sh
./gradlew test --rerun
```

The app accepts a wrong password in LOGIN-05, so this case fails. It has the `known-bug` tag.
To skip the tests with this tag, add `-PskipKnownBugs`. CI uses this option:

```sh
./gradlew test -PskipKnownBugs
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

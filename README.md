# My Demo App: Android tests with Appium and Kotlin

For this QA assignment, I wrote 11 test scenarios for login, logout, and
checkout in [My Demo App for Android][app] by Sauce Labs.

Six are automated: five login tests and a guest purchase of two products,
with login at checkout.

## Start here

- [Run the tests](#running-tests): setup is in [Prerequisites](#prerequisites)
- [Test plan](docs/test-plan.md): scope and priorities
- [Test cases](docs/test-cases.md): steps and expected results
- [Bug reports](docs/bugs.md): four issues I found and documented ( but there are many more :))

## Contents

- [My Demo App: Android tests with Appium and Kotlin](#my-demo-app-android-tests-with-appium-and-kotlin)
  - [Start here](#start-here)
  - [Contents](#contents)
  - [Tech stack](#tech-stack)
  - [Prerequisites](#prerequisites)
  - [Configuration](#configuration)
  - [Running tests](#running-tests)
  - [Project structure](#project-structure)
  - [Architecture diagram](#architecture-diagram)
  - [Approach and design decisions](#approach-and-design-decisions)
    - [One entry point for screens](#one-entry-point-for-screens)
    - [Screens and components](#screens-and-components)
    - [Assertions stay in the tests](#assertions-stay-in-the-tests)
    - [Locators](#locators)
    - [Waits and retries](#waits-and-retries)
    - [Independent tests](#independent-tests)
    - [Use of AI](#use-of-ai)

## Tech stack

| Tool | Use |
| --- | --- |
| Kotlin 2.4.21 and Gradle | Write and build the tests |
| Appium 3.9.1 with UiAutomator2 8.7.3 | Control the app on the emulator |
| Appium Java Client 10.1.1 | Connect the tests to Appium |
| JUnit Jupiter 5.14.5 | Run the tests |
| AssertJ and Awaitility | Check results and wait for UI changes |
| ktlint | Check and format the code |
| GitHub Actions | Run the tests on each push |

## Prerequisites

- JDK 21
- Node.js 24
- Android SDK with `adb`, and `ANDROID_HOME` set to its path
- Android emulator: Pixel 9 with API 36
- Appium 3.9.1 with the UiAutomator2 8.7.3 driver

The repository includes the Gradle wrapper and the [My Demo App 2.3.0][release] APK.

## Configuration

The default settings are in [config.properties][config] and work with a local
Appium server. To change a setting, use an environment variable:

| Variable | Purpose | Default |
| --- | --- | --- |
| `APPIUM_URL` | Appium server | `http://127.0.0.1:4723` |
| `DEVICE_NAME` | Emulator | `emulator-5554` |
| `APP_PATH` | App APK | `apps/mda-android.apk` |

For example:

```sh
APPIUM_URL=http://127.0.0.1:4725 ./gradlew test
```

## Running tests

Start the emulator, then start Appium in a separate terminal:

```sh
appium
```

Run all tests from the repository root:

```sh
./gradlew test
```

`LOGIN-05` fails because of a known bug in the app ([BUG-01][bug]).
To skip it, add `-PskipKnownBugs`:

```sh
./gradlew test -PskipKnownBugs
```

To run one test class:

```sh
./gradlew test --tests "org.example.demoapp.tests.LoginTest"
```

To run the tests again without code changes, add `--rerun`.
The test report is in `build/reports/tests/test/index.html`.

## Project structure

```text
apps/                                  Android APK
docs/                                  Test plan, cases, and bug reports
src/test/
  resources/                           Appium and JUnit settings
  kotlin/org/example/demoapp/
    tests/                             JUnit tests and BaseTest
    screens/                           App and screen objects
      components/                      Menu, header, and product rows
    data/                              Demo users, products, and checkout inputs
    core/                              Driver setup, waits, and failure reports
.github/workflows/e2e-tests.yml        Emulator run and report upload
```

## Architecture diagram

```mermaid
flowchart LR
    Tests["<b>Tests</b><br/>LoginTest<br/>E2EPurchaseTest<br/>SmokeTest"]
    BaseTest["<b>BaseTest</b>"]
    Setup["<b>Driver setup</b><br/>Config<br/>CapabilitiesBuilder<br/>DriverFactory"]
    App["<b>App</b>"]
    Screens["<b>Screens</b><br/>LoginScreen<br/>ProductsScreen<br/>CartScreen<br/>..."]
    Components["<b>Components</b><br/>Header<br/>Menu<br/>ProductCard<br/>CartItem"]
    Wrapper["<b>AppiumDriverWrapper</b>"]
    Appium["<b>Appium server</b><br/>and emulator"]

    Tests -->|extend| BaseTest
    Tests -->|use| App
    BaseTest --> Setup
    BaseTest -->|creates| App
    App --> Screens
    Screens --> Components
    Screens --> Wrapper
    Components --> Wrapper
    Setup -->|starts session| Appium
    Wrapper --> Appium
```

`BaseTest` starts an Appium session and creates an `App` for each test.
The test uses `App` to access the screens. Screens and components send all
actions through `AppiumDriverWrapper`.

## Approach and design decisions

### One entry point for screens

Each test gets an `App` object and uses it to reach every screen, for example
`app.loginScreen` or `app.cartScreen`. A test does not create screens or
handle the driver itself, so it reads like a list of user steps.

### Screens and components

A screen class represents one screen of the app, such as `CartScreen`.
A component represents a part that repeats or appears on many screens, such as
the menu or one product row in the cart. This keeps each class small, and the
same code is not written twice.

### Assertions stay in the tests

Screens perform actions and return values. They do not decide what is correct.
The test also chooses which screen to expect next, because one action can have
different results. For example, login can open the catalog, continue the
checkout, or show an error.

### Locators

I use resource IDs and accessibility IDs where possible. I use XPath mainly to
find a product row by its name or position.

### Waits and retries

I use explicit waits only. `AppiumDriverWrapper` waits before each tap or text
entry, so tests need no fixed delays.

Reading a value does not wait. If the value can change, like the cart count,
the test checks it inside `eventually`, which retries the assertion but not
the action before it.

### Independent tests

Each test starts a new Appium session with clean app data and closes it at the
end. Tests do not depend on each other and can run in any order. They run one
at a time, because they share one emulator.

### Use of AI

I used Claude Code as an assistant. The project rules for it are in
[CLAUDE.md](CLAUDE.md).

[app]: https://github.com/saucelabs/my-demo-app-android
[release]: https://github.com/saucelabs/my-demo-app-android/releases/tag/2.3.0
[config]: src/test/resources/config.properties
[bug]: docs/bugs.md#bug-01-login-accepts-an-incorrect-password

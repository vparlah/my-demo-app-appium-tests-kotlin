# My Demo App

## Project

This repository contains Kotlin and Appium tests for the [Android app](https://github.com/saucelabs/my-demo-app-android).
See `doc/testcases.md` for scenarios and expected results. See `README.md` for setup and run instructions.

## General rules

- Implement only the requested change. Leave unrelated code alone.
- Reuse existing screens, components, and driver operations before adding new ones.
- Prefer composition over new base classes. Add an abstraction only when it solves a current problem.
- Update `README.md` if setup or run instructions change.

## Project structure

Paths are relative to `src/test/kotlin/org/example/demoapp/`.

| Path | Responsibility |
| --- | --- |
| `tests/` | JUnit scenarios, navigation, and AssertJ assertions |
| `screens/<Name>Screen.kt` | Actions and values on one screen |
| `screens/components/` | Shared controls and repeated rows |
| `data/` | Form inputs and product data |
| `core/driver/AppiumDriverWrapper.kt` | Appium operations and action waits |
| `core/assertions/` | Assertion retries |
| `core/extensions/` | JUnit extensions and Kotlin extension functions, such as price parsing |

## Test design

- Extend `BaseTest`. It creates a driver session and an `App` for each test. Do not depend on test order.
- Access screens through `app`. Do not use locators or the driver in test methods.
- Keep assertions in tests. Screens and components expose actions and return observed values.
- Let the test choose the expected destination. Actions must not return the next screen.
  For example, login can open the catalog, continue checkout, or show an error.

## Screens and components

- Use one `<Name>Screen` class per screen. Extend `BaseScreen` and add a lazy property to `App`.
- Implement `waitUntilDisplayed()` with `driver.find()` on visible controls that identify the screen.
- Reuse `header` and `menu` from `BaseScreen`. Extend `BaseComponent` for shared controls and list rows.
- Build form helpers from individual actions. Keep those actions public so a test can omit a field or submit an incomplete form.
- Use `AppiumDriverWrapper` for all UI operations.

## Locators

- Store locators as private properties. Do not cache `WebElement` instances.
- Prefer `AppiumBy.id` or `AppiumBy.accessibilityId`. Use XPath for relationships between elements.
  Escape dynamic text in XPath expressions with `Quotes.escape()`.
- Pass a root locator to `BaseComponent`. Use `child()` so a lookup cannot match a control in another row.
- `productAt(0)` selects the first row in the current UI hierarchy, not necessarily the first item in the list.
  Use `productByName()` to track a product across list changes. Neither method scrolls.

## Waits and synchronization

- After navigation, call `waitUntilDisplayed()` on the expected screen.
- `find()` and `enterText()` wait for visibility. `tap()` also waits for the control to be enabled. Do not add fixed delays.
- Scroll explicitly before reading an off-screen section. Do not hide scrolling in a query.
- Queries read once. Use `textOrNull()` when a view can be absent, such as a validation error.
- If a value can change, put the read and the assertion inside `eventually`. Keep actions outside so retries do not repeat them.

```kotlin
app.productDetailsScreen.addToCart()
eventually { assertThat(app.productDetailsScreen.header.cartItemCount()).isOne() }
```

## Method order

- Put properties before methods. Put protected and private helpers after the public API.
- In screens and components, use this order: `waitUntilDisplayed()`, individual actions, composite actions, component lookups, then value queries.
- Put scrolling first among individual actions. Order the remaining actions and queries by their controls on the screen.
- In the driver wrapper, put waits and actions before immediate reads.
- In tests, put lifecycle methods first, then scenarios, then helpers. Order scenarios by case ID or from simple to complex.
  Each test must run independently of its position in the file.

## Naming conventions

Name actions by intent, not by gesture. For example, use `openLogin()`, not `tapLogin()`.

| Purpose | Examples |
| --- | --- |
| Navigate or submit | `menu.openLogin()`, `loginScreen.submitLogin()` |
| Enter data or scroll | `enterUsername()`, `scrollToPaymentDetails()` |
| Read a value or check a state | `quantity()`, `isLogoutVisible()` |
| Locate an input or control | `usernameField`, `loginButton`, `sameBillingAddressCheckbox` |
| Locate text or an image | `priceLabel`, `highlightsHeading`, `usernameErrorMessage`, `productImage` |

## Verification

Use the Gradle wrapper with JVM 21. See `build.gradle.kts` for dependency versions and `.editorconfig` for style rules.

- Run one test class: `./gradlew test --tests "org.example.demoapp.tests.LoginTest"`.
- Add `-PskipKnownBugs` to skip tests with the `known-bug` tag.
- Before reporting completion, run `./gradlew ktlintFormat` and then `./gradlew check`.
- If the user asks to skip tests, use `./gradlew ktlintCheck compileTestKotlin` for Kotlin changes.
- Report failed or skipped checks. If a test fails, inspect `build/reports/tests/test/index.html`.

## Writing style

- Use ASD-STE100 Simplified Technical English in documentation and comments.
- Keep sentences short. Use comments to explain decisions that the code does not make clear.

---
description: Inspect the Android demo app and implement or review Kotlin Appium screen objects, components, and their navigation.
argument-hint: <screen or component> [review]
---

# Screen object

Task: $ARGUMENTS

Work on the requested screen or component only. Read the current code under
`src/test/kotlin/org/example/demoapp` first. Preserve local edits.
For a review request, report findings and do not change files.

## Inspect the app

1. Read `screens/App.kt`, `screens/base`, `core/driver/AppiumDriverWrapper.kt`
   and the closest screen or component. See `docs/test-cases.md` for the
   user flow.
2. Check `src/test/resources/config.properties`, `adb devices` and the Appium
   server status. Use the configured emulator. Do not run two sessions on it.
3. Navigate through the demo UI with existing screen actions. Inspect the current
   Appium page source or `adb -s <serial> exec-out uiautomator dump /dev/tty`.
   Check the parent, resource ID, accessibility description, visibility and
   clickable target. Inspect hidden, error and scrolled states when relevant.
   Use synthetic data. Do not print or commit raw dumps or payment details.
4. If the emulator is unavailable, check the matching APK resources or app source.
   Report which locators and transitions still need device verification.

## Implement

- Put `<Feature>Screen` in `screens`. Use `Checkout<Step>Screen` for checkout.
  Extend `BaseScreen(driver)` with `AppiumDriverWrapper`. Register the screen
  in `App` as `val featureScreen by lazy { FeatureScreen(driver) }`.
- Put reusable parts in `screens/components`. Extend `BaseComponent(driver, root)`
  and use `child(...)` for scoped locators. Compose components on the owning
  screen, not in `App`. `BaseScreen` already supplies `header` and `menu`.
- Keep private locator properties first, then `waitUntilDisplayed()`, individual
  actions, composite actions and reads. Do not expose `WebElement` to tests.
  Wait for a visible control unique to the screen, not a shared title or header.
- Prefer `AppiumBy.id` or a unique accessibility ID. Use XPath for hierarchy
  when needed. Build product row XPath inside each screen's `productByName()`
  and `productAt()`. Escape names with `Quotes.escape`, reject negative indices
  and convert zero-based indices to XPath positions. Pass the locator, not a
  cached element, to `ProductCard` or `CartItem`.
- Use the wrapper for interactions. Keep reads immediate: `text()` for required
  values and `textOrNull()` for optional views. Keep scrolling explicit with
  `driver.scrollTo(...)`. Do not add sleeps, nested waits or speculative
  wrapper methods.
- Keep assertions in tests. Call screens directly as `app.xxxScreen`. Do not
  make local screen variables or use `with(app...)`. Use `eventually` for
  changing state, never to retry a tap. Take test data from the objects in
  `data/`: `TestProducts` and `TestUsers` match the app's fixed catalog and
  demo users, and `ShippingAddressData` and `PaymentDetailsData` give sample
  form inputs. Pass the cardholder name from the shipping address. Change a
  value for one scenario, such as a quantity, with `copy()` in the test.

## Verify

Exercise the new actions and check the destination on the emulator. For repeated
rows, verify a second row as well as the first. If a check fails, inspect the
failure artifacts before changing the locator. Report app defects rather than
weakening assertions. Remove only temporary probes you created.

Run `./gradlew ktlintFormat` and `./gradlew check`. Report the changed files,
an example call, what ran on the device, and any remaining gaps.

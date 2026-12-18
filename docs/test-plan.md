# Test plan

## Scope and approach

I outlined 11 scenarios for login, logout, and checkout. I automated six of
them with Appium and Kotlin.

The five automated login tests cover valid credentials, a locked account,
missing credentials, and an incorrect password.

The automated purchase test adds two products as a guest and signs in at
checkout. It checks both products and the total including delivery, then
places the order and checks the confirmation.

## Test data

- **Demo users** (from the app's Login screen):
  - `bod@example.com` / `10203040` (standard user)
  - `alice@example.com` / `10203040` (locked-out user)
- **Catalog products:**
  - `Sauce Labs Backpack` ($29.99)
  - `Sauce Labs Backpack (orange)` ($29.99)
- **Checkout:** Use any dummy address and test card details that pass validation.

## Test scenarios

See the [test cases](test-cases.md) for steps and expected results.
The [bug reports](bugs.md) describe the issues found during testing.

### Login and logout

| ID | Scenario | Priority | Automated |
| --- | --- | --- | --- |
| LOGIN-01 | Successful login with valid credentials | High | Yes |
| LOGIN-02 | Login with a locked-out account | High | Yes |
| LOGIN-03 | Login with an empty username | Medium | Yes |
| LOGIN-04 | Login with an empty password | Medium | Yes |
| LOGIN-05 | Login with an incorrect password | High | Yes |
| LOGIN-06 | Successful logout | High | No |
| LOGIN-07 | Login without an internet connection | Medium | No |
| LOGIN-08 | Session persistence after app restart | Medium | No |

#### Findings

- `LOGIN-05`: [BUG-01: Incorrect password accepted][bug-01]
- `LOGIN-07`: [BUG-02: Offline login][bug-02]
- `LOGIN-08`: [BUG-03: Session after restart][bug-03]

### End-to-end purchase flow

| ID | Scenario | Priority | Automated |
| --- | --- | --- | --- |
| E2E-01 | Purchase multiple products with login at checkout | High | Yes |
| E2E-02 | Purchase a single product as a logged-in user | High | No |
| E2E-03 | Change a quantity, remove an item, and check out | Medium | No |

#### Known issue

- `E2E-01`: [BUG-04: Cart item count disappears after Android Back][bug-04]

[bug-01]: bugs.md#bug-01-login-accepts-an-incorrect-password
[bug-02]: bugs.md#bug-02-login-succeeds-without-an-internet-connection
[bug-03]: bugs.md#bug-03-restarting-the-app-signs-the-user-out
[bug-04]: bugs.md#bug-04-cart-item-count-disappears-after-navigating-back-to-the-catalog

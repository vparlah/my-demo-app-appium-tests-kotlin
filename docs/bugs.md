# Bug reports

## BUG-01: Login accepts an incorrect password

1. Open **Menu > Log In**.
2. Enter the standard username and an incorrect password.
3. Tap **Login**.

**Expected:** The user stays on Login and sees a password error.

**Actual:** The catalog opens and the user is signed in.

**Reference:** [Test case LOGIN-05](test-cases.md#login-05-login-with-an-incorrect-password)

## BUG-02: Login succeeds without an internet connection

1. Open **Menu > Log In** while signed out.
2. Turn off Wi-Fi and mobile data.
3. Sign in with the standard account.

**Expected:** The user stays signed out while the device is offline.

**Actual:** The user can sign in without an internet connection.

**Reference:** [Test case LOGIN-07](test-cases.md#login-07-login-without-an-internet-connection)

## BUG-03: Restarting the app signs the user out

1. Sign in and check that the menu shows **Log Out**.
2. Force stop the app without clearing its data.
3. Reopen the app and check the menu.

**Expected:** The user stays signed in. The menu shows **Log Out**.

**Actual:** The menu shows **Log In**. The user must sign in again.

**Reference:** [Test case LOGIN-08](test-cases.md#login-08-session-persistence-after-app-restart)

## BUG-04: Cart item count disappears after navigating back to the catalog

1. Start with an empty cart and open a product.
2. Add it to the cart. Check that the number 1 appears on the cart icon.
3. Use Android Back to return to the catalog.
4. Check the item count on the cart icon.
5. Open the cart.

**Expected:** The number 1 stays visible on the cart icon when you return to
the catalog. The cart contains the product.

**Actual:** The item count disappears, but the product remains in the cart.

**Workaround:** Return via **Menu > Catalog**, as the automated test does.

**Reference:** [Test case E2E-01](test-cases.md#e2e-01-purchase-multiple-products-with-login-at-checkout)

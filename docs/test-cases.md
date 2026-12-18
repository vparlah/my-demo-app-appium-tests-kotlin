# Test cases

Use the [test data in the test plan](test-plan.md#test-data).

## Login and logout

### LOGIN-01: Successful login with valid credentials

**Preconditions:** The user is signed out. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Enter the standard account credentials. | Both fields are filled. |
| 4 | Tap **Login**. | The Products screen opens. |
| 5 | Open the menu. | **Log Out** is visible. The user is signed in. |

### LOGIN-02: Login with a locked-out account

**Preconditions:** The user is signed out. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Enter the locked-out account credentials. | Both fields are filled. |
| 4 | Tap **Login**. | Login stays open with the password error below. |

**Password error:** `Sorry this user has been locked out.`

### LOGIN-03: Login with an empty username

**Preconditions:** The user is signed out. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Enter only the standard account password. | The username stays blank. |
| 4 | Tap **Login**. | Login stays open with `Username is required`. |

### LOGIN-04: Login with an empty password

**Preconditions:** The user is signed out. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Enter only the standard account username. | The password stays blank. |
| 4 | Tap **Login**. | Login stays open with `Enter Password`. |

### LOGIN-05: Login with an incorrect password

**Preconditions:** The user is signed out. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Use the standard username and a wrong password. | Both fields have text. |
| 4 | Tap **Login**. | Login stays open with a password error. |

**Known issue:** [BUG-01: Incorrect password accepted][bug-01]

### LOGIN-06: Successful logout

**Preconditions:** The user is signed in. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log Out** is visible. |
| 2 | Tap **Log Out**. | A dialog asks for confirmation. |
| 3 | Tap **LOGOUT**. | The Login screen opens. |
| 4 | Open the menu. | **Log In** replaces **Log Out**. |

### LOGIN-07: Login without an internet connection

**Preconditions:** The user is signed out. The **Products** screen is open.
The device is online.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log In** is visible. |
| 2 | Tap **Log In**. | The Login screen opens with both fields empty. |
| 3 | Enter the standard account credentials. | Both fields are filled. |
| 4 | Turn off Wi-Fi. | Wi-Fi is off. |
| 5 | Turn off mobile data. | The device has no internet connection. |
| 6 | Return to the app. | The Login screen still shows both fields filled. |
| 7 | Tap **Login**. | The user stays signed out. |

**Known issue:** [BUG-02: Offline login][bug-02]

Restore the network settings after the check. Sign out if needed.

### LOGIN-08: Session persistence after app restart

**Preconditions:** The user is signed in. The **Products** screen is open.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the menu. | **Log Out** is visible. |
| 2 | Force stop the app without clearing its data. | The app stops. |
| 3 | Launch the app again. | The Products screen opens. |
| 4 | Open the menu. | **Log Out** is still visible. |

**Known issue:** [BUG-03: Session after restart][bug-03]

## End-to-end purchase flow

### E2E-01: Purchase multiple products with login at checkout

**Preconditions:** The user is signed out. The cart is empty.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the app. | The product catalog opens. |
| 2 | Add one product to the cart. | The number 1 appears on the cart icon. |
| 3 | Add a different product. | The count on the cart icon changes to 2. |
| 4 | Open the cart. | Each item appears once. The subtotal sums both prices. |
| 5 | Proceed to checkout. | The Login screen opens. |
| 6 | Sign in with the standard account. | The shipping form opens. |
| 7 | Submit the shipping address. | The payment form opens. |
| 8 | Submit the payment details. | The order review opens. |
| 9 | Check both products. | Both names and prices match the cart. |
| 10 | Check the shipping address. | It matches the address entered. |
| 11 | Check payment details. | The name, last four digits, and expiry match. |
| 12 | Check the order total. | It equals the cart subtotal plus delivery. |
| 13 | Place the order. | The **Checkout Complete** screen opens. |

**Known issue:** [BUG-04: Cart item count disappears after Android Back][bug-04]
Use **Menu > Catalog** to return to the catalog.

### E2E-02: Purchase a single product as a logged-in user

**Preconditions:** The user is signed out. The cart is empty.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the app. | The product catalog opens. |
| 2 | Sign in with the standard account. | The product catalog reopens. |
| 3 | Add one product to the cart. | The number 1 appears on the cart icon. |
| 4 | Open the cart. | The cart shows one item at its catalog price. |
| 5 | Proceed to checkout. | The shipping form opens without a login prompt. |
| 6 | Submit the shipping address. | The payment form opens. |
| 7 | Submit the payment details. | The order review shows one item. |
| 8 | Check the order total. | It equals the product price plus delivery. |
| 9 | Place the order. | The **Checkout Complete** screen opens. |

### E2E-03: Change a quantity, remove an item, and check out

**Preconditions:** The user is signed out. The cart is empty.

| # | Action | Expected result |
| --- | --- | --- |
| 1 | Open the app. | The product catalog opens. |
| 2 | Sign in with the standard account. | The product catalog reopens. |
| 3 | Add one product to the cart. | The number 1 appears on the cart icon. |
| 4 | Add a different product. | The count on the cart icon changes to 2. |
| 5 | Open the cart. | Each item appears once. The subtotal sums both prices. |
| 6 | Increase the first product's quantity to 2. | The cart shows 3 items. |
| 7 | Check the subtotal. | It increases by the first product's unit price. |
| 8 | Remove the second product. | Only 2 units of the first product remain. |
| 9 | Check the subtotal. | It equals twice the first product's unit price. |
| 10 | Proceed to checkout. | The shipping form opens. |
| 11 | Submit the shipping address. | The payment form opens. |
| 12 | Submit the payment details. | Only the first product appears in review. |
| 13 | Check the total. | It equals the updated subtotal plus delivery. |
| 14 | Place the order. | The **Checkout Complete** screen opens. |

[bug-01]: bugs.md#bug-01-login-accepts-an-incorrect-password
[bug-02]: bugs.md#bug-02-login-succeeds-without-an-internet-connection
[bug-03]: bugs.md#bug-03-restarting-the-app-signs-the-user-out
[bug-04]: bugs.md#bug-04-cart-item-count-disappears-after-navigating-back-to-the-catalog

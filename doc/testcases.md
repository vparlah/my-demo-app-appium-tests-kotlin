# Manual test cases

## Login

Run each case separately in the Android demo app. Start signed out and use English.

1. On the Products screen, open the menu and tap **Login**.
2. Enter the values from one row. Leave the indicated fields empty.
3. Tap **Login** and check the expected result.

| ID | Scenario | Username | Password | Expected result |
| --- | --- | --- | --- | --- |
| LOGIN-01 | Valid user | `bod@example.com` | `10203040` | The Products screen opens. Open the menu and check that **Log Out** is visible. |
| LOGIN-02 | Locked user | `alice@example.com` | `10203040` | The Login screen stays open. The password field shows `Sorry this user has been locked out.` |
| LOGIN-03 | Missing username | Leave empty | `10203040` | The username field shows `Username is required`. |
| LOGIN-04 | Missing password | `bod@example.com` | Leave empty | The password field shows `Enter Password`. |
| LOGIN-05 | Wrong password | `bod@example.com` | `wrong` | The app rejects the login and shows an error at the password field. |

**Known issue (LOGIN-05):** The app accepts the wrong password. The automated test checks the expected rejection.
It has the `known-bug` tag and does not run by default.

## End-to-end tests

### E2E-01: Guest user can purchase two products

**Goal:** Verify that both products stay in the cart after login and that the app calculates the order total correctly.

**Preconditions:** Use Sauce Labs My Demo App on Android. Start signed out with an empty cart. Use English and US dollars.

#### Test data

Use these values only in the demo app.

| Field | Value |
| --- | --- |
| First product | Sauce Labs Backpack, quantity 1, $29.99 |
| Second product | Sauce Labs Backpack (orange), quantity 1, $29.99 |
| Username | `bod@example.com` |
| Password | `10203040` |
| Full name and cardholder | Test User |
| Address Line 1 | 123 Example St |
| Address Line 2 | Leave empty |
| City | Boston |
| State/Region | MA |
| Zip Code | `02110` |
| Country | United States |
| Test card number | `4111 1111 1111 1111` |
| Expiration date | `12/30` |
| Security code | `123` |
| Billing address | Same as shipping address |

#### Steps and expected results

| Step | Action | Expected result |
| --- | --- | --- |
| 1 | Open the app. | The Products screen opens. The cart icon has no badge. |
| 2 | Open **Sauce Labs Backpack**. | The name matches the first product. The price is $29.99 and the quantity is 1. |
| 3 | Tap **Add to cart**. | The cart badge shows 1. |
| 4 | Open the menu and tap **Catalog**. | The Products screen opens. The cart badge still shows 1. |
| 5 | Open **Sauce Labs Backpack (orange)** from the catalog. | The name includes `(orange)`. The price is $29.99 and the quantity is 1. |
| 6 | Tap **Add to cart**, then tap the cart icon. | The cart badge shows 2. The My Cart screen opens. |
| 7 | Check the cart rows and totals. | The cart contains exactly the two products listed above, in either order. Each has quantity 1 and costs $29.99. The total is **2 items, $59.98**. |
| 8 | Tap **Proceed To Checkout**. | The Login screen opens. |
| 9 | Enter the username and password from the test data. Tap **Login**. | The shipping address form opens without a login error. |
| 10 | Enter the shipping address from the test data. Tap **To Payment**. | The payment form opens. |
| 11 | Enter the cardholder name and test card details. Keep the billing address the same as the shipping address. Tap **Review Order**. | The Review your order screen opens. |
| 12 | Check the products on the review screen. | Both product names match the cart, including `(orange)`. Each price is $29.99. The total item count is 2. |
| 13 | Scroll to the delivery address. | The address is Test User, 123 Example St, Boston, MA, United States, `02110`. The leading zero is present. |
| 14 | Scroll to the payment method. | The cardholder is Test User. The card ends in `1111` and expires `12/30`. The billing address matches the shipping address. |
| 15 | Read the delivery fee. Add it to $59.98 and compare the result with the displayed total. | The item count is 2. The order total equals **$59.98 + the displayed delivery fee**. For example, a $5.99 fee gives $65.97. |
| 16 | Tap **Place Order**. | The **Checkout Complete** screen opens. It shows **Thank you for your order** and the **Continue Shopping** button. |

#### Known issue: Android Back

After Android Back, the catalog can hide the badge even though the cart still contains the first product.
E2E-01 uses **Menu > Catalog** instead and checks that the badge still shows 1.

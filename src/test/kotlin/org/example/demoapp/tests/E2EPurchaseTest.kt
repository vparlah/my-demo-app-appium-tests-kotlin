package org.example.demoapp.tests

import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.example.demoapp.core.extensions.parseUsd
import org.example.demoapp.data.PaymentDetailsData
import org.example.demoapp.data.Product
import org.example.demoapp.data.ShippingAddressData
import org.example.demoapp.data.TestProducts
import org.example.demoapp.data.TestUsers
import org.example.demoapp.screens.ProductDetailsScreen
import org.example.demoapp.screens.components.CartItem
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class E2EPurchaseTest : BaseTest() {
    @Test
    fun `E2E-01 purchase multiple products with login at checkout`() {
        // Prepare test data
        val testProducts = listOf(TestProducts.backpack, TestProducts.orangeBackpack)
        val cartSubtotal = testProducts.sumOf { it.price * it.quantity.toBigDecimal() }
        val shippingAddressDetails = ShippingAddressData.default
        val paymentDetails = PaymentDetailsData.default(cardholderName = shippingAddressDetails.fullName)

        // Products screen is visible and the cart is empty
        app.productsScreen.waitUntilDisplayed()
        assertThat(app.productsScreen.header.cartItemCount()).isZero()

        // Add the first product
        app.productsScreen.productByName(TestProducts.backpack.name).open()
        app.productDetailsScreen.addProductToCart(TestProducts.backpack)
        eventually { assertThat(app.productDetailsScreen.header.cartItemCount()).isOne() }

        // Go back to the catalog
        app.productDetailsScreen.header.openMenu()
        app.productDetailsScreen.menu.openCatalog()
        app.productsScreen.waitUntilDisplayed()
        eventually { assertThat(app.productsScreen.header.cartItemCount()).isOne() }

        // Add the second product and open the cart
        app.productsScreen.productByName(TestProducts.orangeBackpack.name).open()
        app.productDetailsScreen.addProductToCart(TestProducts.orangeBackpack)
        eventually { assertThat(app.productDetailsScreen.header.cartItemCount()).isEqualTo(2) }
        app.productDetailsScreen.header.openCart()

        // Check the cart and proceed to checkout
        app.cartScreen.waitUntilDisplayed()
        assertThat(app.cartScreen.itemCount()).isEqualTo(2)
        assertThat(app.cartScreen.total().parseUsd()).isEqualByComparingTo(cartSubtotal)
        assertThat(listOf(app.cartScreen.productAt(0), app.cartScreen.productAt(1)).map { it.toProduct() })
            .containsExactlyInAnyOrderElementsOf(testProducts)
        app.cartScreen.proceedToCheckout()

        // Log in
        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.login(TestUsers.standard)

        // Enter the shipping address
        app.checkoutShippingAddressScreen.waitUntilDisplayed()
        app.checkoutShippingAddressScreen.enterShippingAddress(shippingAddressDetails)
        app.checkoutShippingAddressScreen.proceedToPayment()

        // Enter the payment details
        app.checkoutPaymentDetailsScreen.waitUntilDisplayed()
        app.checkoutPaymentDetailsScreen.enterPaymentDetails(paymentDetails)
        app.checkoutPaymentDetailsScreen.reviewOrder()

        // Check the products on the review screen
        app.checkoutReviewOrderScreen.waitUntilDisplayed()
        val cards = listOf(app.checkoutReviewOrderScreen.productAt(0), app.checkoutReviewOrderScreen.productAt(1))
        // The review cards do not show the quantity.
        assertThat(cards.map { it.name() to it.price().parseUsd() })
            .containsExactlyInAnyOrderElementsOf(testProducts.map { it.name to it.price })

        // Check the shipping address
        app.checkoutReviewOrderScreen.scrollToShippingAddress()
        assertThat(app.checkoutReviewOrderScreen.recipientName()).isEqualTo(shippingAddressDetails.fullName)
        assertThat(app.checkoutReviewOrderScreen.streetAddress()).isEqualTo(shippingAddressDetails.addressLine1)
        assertThat(
            app.checkoutReviewOrderScreen.cityAndState(),
        ).isEqualTo("${shippingAddressDetails.city}, ${shippingAddressDetails.state}")
        assertThat(
            app.checkoutReviewOrderScreen.countryAndZipCode(),
        ).isEqualTo("${shippingAddressDetails.country}, ${shippingAddressDetails.zipCode}")

        // Check the payment details
        app.checkoutReviewOrderScreen.scrollToPaymentDetails()
        assertThat(app.checkoutReviewOrderScreen.cardholderName()).isEqualTo(paymentDetails.fullName)
        assertThat(
            app.checkoutReviewOrderScreen.cardLastFour(),
        ).isEqualTo(paymentDetails.cardNumber.takeLast(4))
        assertThat(app.checkoutReviewOrderScreen.expirationDate()).isEqualTo(paymentDetails.expirationDate)
        assertThat(
            app.checkoutReviewOrderScreen.billingAddress(),
        ).isEqualTo("Billing address is the same as shipping address")

        // Check the total and place the order
        app.checkoutReviewOrderScreen.scrollToDelivery()
        val deliveryFee = app.checkoutReviewOrderScreen.deliveryFee().parseUsd()
        assertThat(app.checkoutReviewOrderScreen.itemCount()).isEqualTo(2)
        assertThat(app.checkoutReviewOrderScreen.total().parseUsd()).isEqualByComparingTo(cartSubtotal + deliveryFee)
        app.checkoutReviewOrderScreen.placeOrder()

        // Checkout is complete
        app.checkoutCompleteScreen.waitUntilDisplayed()
        assertThat(app.checkoutCompleteScreen.title()).isEqualTo("Checkout Complete")
        assertThat(app.checkoutCompleteScreen.thankYouMessage()).isEqualTo("Thank you for your order")
    }

    private fun ProductDetailsScreen.addProductToCart(product: Product) {
        waitUntilDisplayed()
        assertThat(name()).isEqualTo(product.name)
        assertThat(price().parseUsd()).isEqualByComparingTo(product.price)
        assertThat(quantity()).isOne()

        repeat(product.quantity - 1) { increaseQuantity() }
        eventually { assertThat(quantity()).isEqualTo(product.quantity) }
        addToCart()
    }

    private fun CartItem.toProduct(): Product {
        val name = name()
        val price = price().parseUsd()
        scrollToQuantity()
        return Product(name, price, quantity())
    }
}

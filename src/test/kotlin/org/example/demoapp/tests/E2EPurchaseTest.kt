package org.example.demoapp.tests

import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.example.demoapp.data.PaymentDetails
import org.example.demoapp.data.Product
import org.example.demoapp.data.ShippingAddress
import org.example.demoapp.data.User
import org.example.demoapp.screens.components.CartItem
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class E2EPurchaseTest : BaseTest() {
    @Test
    fun `E2E-01 guest user can purchase two products`() {
        val backpack = Product("Sauce Labs Backpack", BigDecimal("29.99"), quantity = 1)
        val orangeBackpack = Product("Sauce Labs Backpack (orange)", BigDecimal("29.99"), quantity = 1)
        val subtotal = BigDecimal("59.98")
        val user = User("bod@example.com", "10203040")
        val address =
            ShippingAddress(
                fullName = "Test User",
                addressLine1 = "123 Example St",
                city = "Boston",
                state = "MA",
                zipCode = "02110",
                country = "United States",
            )
        val payment =
            PaymentDetails(
                fullName = address.fullName,
                cardNumber = "4111111111111111",
                expirationDate = "12/30",
                securityCode = "123",
            )

        app.productsScreen.waitUntilDisplayed()
        assertThat(app.productsScreen.header.cartItemCount()).isZero()
        addProduct(backpack)
        eventually { assertThat(app.productDetailsScreen.header.cartItemCount()).isOne() }

        app.productDetailsScreen.header.openMenu()
        app.productDetailsScreen.menu.openCatalog()
        app.productsScreen.waitUntilDisplayed()
        eventually { assertThat(app.productsScreen.header.cartItemCount()).isOne() }

        addProduct(orangeBackpack)
        eventually { assertThat(app.productDetailsScreen.header.cartItemCount()).isEqualTo(2) }
        app.productDetailsScreen.header.openCart()

        app.cartScreen.waitUntilDisplayed()
        assertThat(app.cartScreen.itemCount()).isEqualTo(2)
        assertThat(app.cartScreen.total().parseUsd()).isEqualByComparingTo(subtotal)
        assertThat(listOf(app.cartScreen.productAt(0), app.cartScreen.productAt(1)).map { it.toProduct() })
            .containsExactlyInAnyOrder(backpack, orangeBackpack)
        app.cartScreen.proceedToCheckout()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.login(user)

        app.checkoutShippingAddressScreen.waitUntilDisplayed()
        app.checkoutShippingAddressScreen.enterShippingAddress(address)
        app.checkoutShippingAddressScreen.proceedToPayment()

        app.checkoutPaymentDetailsScreen.waitUntilDisplayed()
        app.checkoutPaymentDetailsScreen.enterPaymentDetails(payment)
        app.checkoutPaymentDetailsScreen.reviewOrder()

        app.checkoutReviewOrderScreen.waitUntilDisplayed()
        val cards = listOf(app.checkoutReviewOrderScreen.productAt(0), app.checkoutReviewOrderScreen.productAt(1))
        // The review cards do not show the quantity.
        assertThat(cards.map { it.name() to it.price().parseUsd() })
            .containsExactlyInAnyOrder(backpack.name to backpack.price, orangeBackpack.name to orangeBackpack.price)

        app.checkoutReviewOrderScreen.scrollToShippingAddress()
        assertThat(app.checkoutReviewOrderScreen.recipientName()).isEqualTo(address.fullName)
        assertThat(app.checkoutReviewOrderScreen.streetAddress()).isEqualTo(address.addressLine1)
        assertThat(app.checkoutReviewOrderScreen.cityAndState()).isEqualTo("${address.city}, ${address.state}")
        assertThat(
            app.checkoutReviewOrderScreen.countryAndZipCode(),
        ).isEqualTo("${address.country}, ${address.zipCode}")

        app.checkoutReviewOrderScreen.scrollToPaymentDetails()
        assertThat(app.checkoutReviewOrderScreen.cardholderName()).isEqualTo(payment.fullName)
        assertThat(app.checkoutReviewOrderScreen.cardLastFour()).isEqualTo(payment.cardNumber.takeLast(4))
        assertThat(app.checkoutReviewOrderScreen.expirationDate()).isEqualTo(payment.expirationDate)
        assertThat(
            app.checkoutReviewOrderScreen.billingAddress(),
        ).isEqualTo("Billing address is the same as shipping address")

        app.checkoutReviewOrderScreen.scrollToDelivery()
        val deliveryFee = app.checkoutReviewOrderScreen.deliveryFee().parseUsd()
        assertThat(app.checkoutReviewOrderScreen.itemCount()).isEqualTo(2)
        assertThat(app.checkoutReviewOrderScreen.total().parseUsd()).isEqualByComparingTo(subtotal + deliveryFee)
        app.checkoutReviewOrderScreen.placeOrder()

        app.checkoutCompleteScreen.waitUntilDisplayed()
        assertThat(app.checkoutCompleteScreen.title()).isEqualTo("Checkout Complete")
        assertThat(app.checkoutCompleteScreen.thankYouMessage()).isEqualTo("Thank you for your order")
    }

    private fun addProduct(product: Product) {
        app.productsScreen.productByName(product.name).open()
        app.productDetailsScreen.waitUntilDisplayed()
        assertThat(app.productDetailsScreen.name()).isEqualTo(product.name)
        assertThat(app.productDetailsScreen.price().parseUsd()).isEqualByComparingTo(product.price)
        assertThat(app.productDetailsScreen.quantity()).isOne()
        repeat(product.quantity - 1) { app.productDetailsScreen.increaseQuantity() }
        eventually { assertThat(app.productDetailsScreen.quantity()).isEqualTo(product.quantity) }
        app.productDetailsScreen.addToCart()
    }

    private fun CartItem.toProduct(): Product {
        val name = name()
        val price = price().parseUsd()
        scrollToQuantity()
        return Product(name, price, quantity())
    }

    private fun String.parseUsd(): BigDecimal = trim().removePrefix("$").trim().toBigDecimal()
}

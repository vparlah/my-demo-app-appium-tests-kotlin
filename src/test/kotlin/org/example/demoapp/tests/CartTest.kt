package org.example.demoapp.tests

import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.junit.jupiter.api.Test

class CartTest : BaseTest() {
    @Test
    fun `changing and removing one product leaves the other unchanged`() {
        val firstName = addProductAt(0)
        with(app.productDetailsScreen) {
            eventually { assertThat(header.cartItemCount()).isOne() }
            header.openMenu()
            menu.tapCatalog()
        }

        val thirdName = addProductAt(2)
        with(app.productDetailsScreen) {
            eventually { assertThat(header.cartItemCount()).isEqualTo(2) }
            header.openCart()
        }

        with(app.cartScreen) {
            waitUntilDisplayed()
            val first = productByName(firstName)
            val third = productByName(thirdName)
            eventually {
                assertThat(
                    listOf(productAt(0).name(), productAt(1).name()),
                ).containsExactlyInAnyOrder(firstName, thirdName)
            }
            first.increaseQuantity()
            eventually { assertThat(first.quantity()).isEqualTo(2) }
            first.decreaseQuantity()
            eventually { assertThat(first.quantity()).isOne() }
            first.remove()
            eventually {
                assertThat(header.cartItemCount()).isOne()
                assertThat(productAt(0).name()).isEqualTo(thirdName)
                assertThat(third.quantity()).isOne()
            }
        }
    }

    @Test
    fun `cart badge and cart show the quantity added`() {
        val productName = "Sauce Labs Backpack"
        app.productsScreen.waitUntilDisplayed()
        assertThat(app.productsScreen.header.cartItemCount()).isZero()
        app.productsScreen.productByName(productName).open()

        with(app.productDetailsScreen) {
            waitUntilDisplayed()
            increaseQuantity()
            addToCart()
            eventually { assertThat(header.cartItemCount()).isEqualTo(2) }
            header.openCart()
        }

        with(app.cartScreen) {
            waitUntilDisplayed()
            eventually {
                assertThat(productAt(0).name()).isEqualTo(productName)
                assertThat(productByName(productName).quantity()).isEqualTo(2)
                assertThat(header.cartItemCount()).isEqualTo(2)
            }
        }
    }

    private fun addProductAt(index: Int): String {
        app.productsScreen.waitUntilDisplayed()
        app.productsScreen.productAt(index).open()
        with(app.productDetailsScreen) {
            waitUntilDisplayed()
            val productName = name()
            addToCart()
            return productName
        }
    }
}

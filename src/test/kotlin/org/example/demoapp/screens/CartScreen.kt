package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseScreen
import org.example.demoapp.screens.components.CartItem
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.Quotes

class CartScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val cart = AppiumBy.id("cartCL")
    private val itemCountLabel = AppiumBy.id("itemsTV")
    private val totalLabel = AppiumBy.id("totalPriceTV")
    private val checkoutButton = AppiumBy.accessibilityId("Confirms products for checkout")

    override fun waitUntilDisplayed() {
        driver.find(cart)
    }

    fun proceedToCheckout() = driver.tap(checkoutButton)

    fun productByName(name: String): CartItem {
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='productRV']/*"
        val title = ".//*[substring-after(@resource-id, ':id/')='titleTV' and @text=${Quotes.escape(name)}]"
        return CartItem(driver, By.xpath("$productRowsXPath[$title]"))
    }

    /** Index 0 is the first item in the current list hierarchy. */
    fun productAt(index: Int): CartItem {
        require(index >= 0) { "Product index must not be negative" }
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='productRV']/*"
        return CartItem(driver, By.xpath("$productRowsXPath[${index + 1}]"))
    }

    fun itemCount(): Int = driver.text(itemCountLabel).substringBefore(' ').toInt()

    fun total(): String = driver.text(totalLabel)
}

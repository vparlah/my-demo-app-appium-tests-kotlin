package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseScreen
import org.example.demoapp.screens.components.ProductCard
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.Quotes

class ProductsScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val productList = AppiumBy.id("productRV")

    override fun waitUntilDisplayed() {
        driver.find(productList)
    }

    // TODO: Add scrollToProduct(name) for products outside the current list hierarchy.

    fun productByName(name: String): ProductCard {
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='productRV']/*"
        val title = ".//*[substring-after(@resource-id, ':id/')='titleTV' and @text=${Quotes.escape(name)}]"
        return ProductCard(driver, By.xpath("$productRowsXPath[$title]"))
    }

    /** Index 0 is the first card in the current list hierarchy. */
    fun productAt(index: Int): ProductCard {
        require(index >= 0) { "Product index must not be negative" }
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='productRV']/*"
        return ProductCard(driver, By.xpath("$productRowsXPath[${index + 1}]"))
    }
}

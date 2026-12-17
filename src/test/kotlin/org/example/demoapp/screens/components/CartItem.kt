package org.example.demoapp.screens.components

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseComponent
import org.openqa.selenium.By

class CartItem(
    driver: AppiumDriverWrapper,
    root: By,
) : BaseComponent(driver, root) {
    private val titleLabel = child(AppiumBy.id("titleTV"))
    private val priceLabel = child(AppiumBy.id("priceTV"))
    private val decreaseButton = child(AppiumBy.id("minusIV"))
    private val quantityLabel = child(AppiumBy.id("noTV"))
    private val increaseButton = child(AppiumBy.id("plusIV"))
    private val removeButton = child(AppiumBy.id("removeBt"))

    fun scrollToQuantity() = driver.scrollTo(quantityLabel)

    fun decreaseQuantity() = driver.tap(decreaseButton)

    fun increaseQuantity() = driver.tap(increaseButton)

    fun remove() = driver.tap(removeButton)

    fun name(): String = driver.text(titleLabel)

    fun price(): String = driver.text(priceLabel)

    fun quantity(): Int = driver.text(quantityLabel).toInt()
}

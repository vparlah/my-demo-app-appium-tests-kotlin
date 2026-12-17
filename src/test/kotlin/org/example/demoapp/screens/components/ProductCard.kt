package org.example.demoapp.screens.components

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseComponent
import org.openqa.selenium.By

class ProductCard(
    driver: AppiumDriverWrapper,
    root: By,
) : BaseComponent(driver, root) {
    private val productImage = child(AppiumBy.id("productIV"))
    private val titleLabel = child(AppiumBy.id("titleTV"))
    private val priceLabel = child(AppiumBy.id("priceTV"))

    fun open() = driver.tap(productImage)

    fun name(): String = driver.text(titleLabel)

    fun price(): String = driver.text(priceLabel)
}

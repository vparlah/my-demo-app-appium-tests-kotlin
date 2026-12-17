package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseScreen

class CheckoutCompleteScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val titleLabel = AppiumBy.id("completeTV")
    private val thankYouLabel = AppiumBy.id("thankYouTV")
    private val shippingStatusLabel = AppiumBy.id("swagTV")
    private val dispatchMessageLabel = AppiumBy.id("orderTV")
    private val continueShoppingButton = AppiumBy.id("shoopingBt")

    override fun waitUntilDisplayed() {
        driver.find(titleLabel)
        driver.find(thankYouLabel)
        driver.find(continueShoppingButton)
    }

    fun continueShopping() = driver.tap(continueShoppingButton)

    fun title(): String = driver.text(titleLabel)

    fun thankYouMessage(): String = driver.text(thankYouLabel)

    fun shippingStatus(): String = driver.text(shippingStatusLabel)

    fun dispatchMessage(): String = driver.text(dispatchMessageLabel)
}

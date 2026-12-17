package org.example.demoapp.screens.components

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseComponent

class Header(
    driver: AppiumDriverWrapper,
) : BaseComponent(driver, AppiumBy.id("header")) {
    private val menuButton = child(AppiumBy.id("menuIV"))
    private val cartButton = child(AppiumBy.id("cartRL"))
    private val cartBadge = child(AppiumBy.id("cartTV"))

    fun openMenu() = driver.tap(menuButton)

    fun openCart() = driver.tap(cartButton)

    /** The app hides the badge when the cart is empty. */
    fun cartItemCount(): Int = driver.textOrNull(cartBadge)?.toInt() ?: 0
}

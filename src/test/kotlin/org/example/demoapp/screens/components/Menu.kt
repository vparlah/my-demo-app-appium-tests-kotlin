package org.example.demoapp.screens.components

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseComponent

class Menu(
    driver: AppiumDriverWrapper,
) : BaseComponent(driver, AppiumBy.id("menuRV")) {
    private val catalogItem = child(AppiumBy.androidUIAutomator("""new UiSelector().text("Catalog")"""))
    private val loginItem = child(AppiumBy.accessibilityId("Login Menu Item"))
    private val logoutItem = child(AppiumBy.accessibilityId("Logout Menu Item"))

    fun openCatalog() = driver.tap(catalogItem)

    fun openLogin() = driver.tap(loginItem)

    /** The app shows Log Out only for a signed-in user. */
    fun isLogoutVisible(): Boolean = driver.textOrNull(logoutItem) != null
}

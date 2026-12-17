package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.data.User
import org.example.demoapp.screens.base.BaseScreen

class LoginScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val usernameField = AppiumBy.id("nameET")
    private val passwordField = AppiumBy.id("passwordET")
    private val loginButton = AppiumBy.accessibilityId("Tap to login with given credentials")
    private val usernameErrorMessage = AppiumBy.id("nameErrorTV")
    private val passwordErrorMessage = AppiumBy.id("passwordErrorTV")

    override fun waitUntilDisplayed() {
        driver.find(usernameField)
        driver.find(passwordField)
        driver.find(loginButton)
    }

    fun enterUsername(username: String) = driver.enterText(usernameField, username)

    fun enterPassword(password: String) = driver.enterText(passwordField, password)

    fun submitLogin() = driver.tap(loginButton)

    fun login(user: User) {
        enterUsername(user.username)
        enterPassword(user.password)
        submitLogin()
    }

    fun usernameError(): String? = driver.textOrNull(usernameErrorMessage)

    fun passwordError(): String? = driver.textOrNull(passwordErrorMessage)
}

package org.example.demoapp.tests

import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.example.demoapp.data.TestUsers
import org.example.demoapp.screens.ProductsScreen
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test

class LoginTest : BaseTest() {
    @Test
    fun `LOGIN-01 valid user logs in`() {
        app.productsScreen.openLogin()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.login(TestUsers.standard)

        app.productsScreen.waitUntilDisplayed()
        app.productsScreen.header.openMenu()
        eventually { assertThat(app.productsScreen.menu.isLogoutVisible()).isTrue() }
    }

    @Test
    fun `LOGIN-02 locked user cannot log in`() {
        app.productsScreen.openLogin()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.login(TestUsers.lockedOut)

        eventually { assertThat(app.loginScreen.passwordError()).isEqualTo("Sorry this user has been locked out.") }
    }

    @Test
    fun `LOGIN-03 username is necessary`() {
        app.productsScreen.openLogin()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.enterPassword(TestUsers.standard.password)
        app.loginScreen.submitLogin()

        eventually { assertThat(app.loginScreen.usernameError()).isEqualTo("Username is required") }
    }

    @Test
    fun `LOGIN-04 password is necessary`() {
        app.productsScreen.openLogin()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.enterUsername(TestUsers.standard.username)
        app.loginScreen.submitLogin()

        eventually { assertThat(app.loginScreen.passwordError()).isEqualTo("Enter Password") }
    }

    // Finding #1: the app accepts any password. This test asserts the expected product behavior.
    @Test
    @Tag("known-bug")
    fun `LOGIN-05 wrong password is rejected`() {
        app.productsScreen.openLogin()

        app.loginScreen.waitUntilDisplayed()
        app.loginScreen.login(TestUsers.standard.copy(password = "wrong"))

        eventually {
            assertThat(app.loginScreen.passwordError())
                .describedAs("App accepted a wrong password")
                .isNotNull()
        }
    }

    private fun ProductsScreen.openLogin() {
        waitUntilDisplayed()
        header.openMenu()
        menu.openLogin()
    }
}

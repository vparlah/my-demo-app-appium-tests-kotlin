package org.example.demoapp.tests

import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.example.demoapp.data.User
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test

class LoginTest : BaseTest() {
    @Test
    fun `LOGIN-01 valid user logs in`() {
        openLogin()
        app.loginScreen.login(User("bod@example.com", "10203040"))

        app.productsScreen.waitUntilDisplayed()
        app.productsScreen.header.openMenu()
        eventually { assertThat(app.productsScreen.menu.isLogoutVisible()).isTrue() }
    }

    @Test
    fun `LOGIN-02 locked user cannot log in`() {
        openLogin()
        app.loginScreen.login(User("alice@example.com", "10203040"))

        eventually { assertThat(app.loginScreen.passwordError()).isEqualTo("Sorry this user has been locked out.") }
        app.loginScreen.waitUntilDisplayed()
    }

    @Test
    fun `LOGIN-03 username is necessary`() {
        openLogin()
        app.loginScreen.enterPassword("10203040")
        app.loginScreen.submitLogin()

        eventually { assertThat(app.loginScreen.usernameError()).isEqualTo("Username is required") }
    }

    @Test
    fun `LOGIN-04 password is necessary`() {
        openLogin()
        app.loginScreen.enterUsername("bod@example.com")
        app.loginScreen.submitLogin()

        eventually { assertThat(app.loginScreen.passwordError()).isEqualTo("Enter Password") }
    }

    // Finding #1: the app accepts any password. This test asserts the expected product behavior.
    @Test
    @Tag("known-bug")
    fun `LOGIN-05 wrong password is rejected`() {
        openLogin()
        app.loginScreen.login(User("bod@example.com", "wrong"))

        eventually {
            assertThat(app.loginScreen.passwordError())
                .describedAs("App accepted a wrong password")
                .isNotNull()
        }
    }

    private fun openLogin() {
        app.productsScreen.waitUntilDisplayed()
        app.productsScreen.header.openMenu()
        app.productsScreen.menu.openLogin()
        app.loginScreen.waitUntilDisplayed()
    }
}

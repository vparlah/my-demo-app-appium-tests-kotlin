package org.example.demoapp.tests

import org.junit.jupiter.api.Test

class SmokeTest : BaseTest() {
    @Test
    fun `test app is opened`() {
        app.productsScreen.waitUntilDisplayed()
    }
}

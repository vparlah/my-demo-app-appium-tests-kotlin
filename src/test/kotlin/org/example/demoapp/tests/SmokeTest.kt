package org.example.demoapp.tests

import org.junit.jupiter.api.Test

class SmokeTest : BaseTest() {
    @Test
    fun `app opens the product catalog`() {
        app.productsScreen.waitUntilDisplayed()
    }
}

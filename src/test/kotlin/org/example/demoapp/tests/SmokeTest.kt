package org.example.demoapp.tests

import io.appium.java_client.AppiumBy
import org.assertj.core.api.Assertions.assertThat
import org.example.demoapp.core.assertions.eventually
import org.junit.jupiter.api.Test

class SmokeTest : BaseTest() {
    @Test
    fun `test app is opened`() {
        eventually {
            assertThat(driver.findElement(AppiumBy.id("productRV")).isDisplayed).isTrue()
        }
    }
}

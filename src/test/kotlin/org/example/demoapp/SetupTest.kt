package org.example.demoapp

import io.appium.java_client.android.options.UiAutomator2Options
import org.assertj.core.api.Assertions.assertThat
import org.awaitility.kotlin.await
import org.awaitility.kotlin.untilAsserted
import org.junit.jupiter.api.Test

class SetupTest {
    @Test
    fun `android options have the correct platform and driver`() {
        val options = UiAutomator2Options()

        assertThat(options.platformName.toString()).isEqualToIgnoringCase("android")
        assertThat(options.automationName).hasValue("UIAutomator2")
    }

    @Test
    fun `await waits until the condition is true`() {
        val start = System.currentTimeMillis()

        await untilAsserted {
            assertThat(System.currentTimeMillis() - start).isGreaterThan(200)
        }
    }
}

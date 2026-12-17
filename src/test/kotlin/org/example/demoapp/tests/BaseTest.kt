package org.example.demoapp.tests

import io.appium.java_client.android.AndroidDriver
import org.example.demoapp.core.config.Config
import org.example.demoapp.core.driver.CapabilitiesBuilder
import org.example.demoapp.core.driver.DriverFactory
import org.example.demoapp.core.extensions.FailureArtifactsExtension
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.extension.RegisterExtension

abstract class BaseTest {
    internal lateinit var driver: AndroidDriver
        private set

    @JvmField
    @RegisterExtension
    val failureArtifacts = FailureArtifactsExtension { driver }

    @BeforeEach
    fun startTestSession() {
        val androidCapabilities = CapabilitiesBuilder.getAndroidCapabilities(Config)
        driver = DriverFactory.createAndroidDriver(Config.appiumUrl, androidCapabilities)
    }

    @AfterEach
    fun stopTestSession() {
        if (::driver.isInitialized) driver.quit()
    }
}

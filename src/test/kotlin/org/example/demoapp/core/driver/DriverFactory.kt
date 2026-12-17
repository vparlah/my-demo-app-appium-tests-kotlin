package org.example.demoapp.core.driver

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import org.slf4j.LoggerFactory
import java.net.URI
import java.time.Duration
import kotlin.jvm.optionals.getOrNull

object DriverFactory {
    private val log = LoggerFactory.getLogger(DriverFactory::class.java)

    fun createAndroidDriver(
        appiumUrl: String,
        capabilities: UiAutomator2Options,
    ): AndroidDriver {
        log.info("Starting Appium session on {} ({})", capabilities.deviceName.getOrNull(), appiumUrl)
        return AndroidDriver(URI.create(appiumUrl).toURL(), capabilities).apply {
            manage().timeouts().implicitlyWait(Duration.ZERO)
        }
    }
}

package org.example.demoapp.core.driver

import io.appium.java_client.android.options.UiAutomator2Options
import org.example.demoapp.core.config.Config
import java.time.Duration

object CapabilitiesBuilder {
    fun getAndroidCapabilities(config: Config): UiAutomator2Options {
        val caps =
            UiAutomator2Options()
                .setDeviceName(config.deviceName)
                .setApp(config.appPath)
                .setAppPackage(config.appPackage)
                .setAppActivity(config.appStartActivity)
                .setNoReset(false)
                .setAutoGrantPermissions(true)
                .setLanguage("en")
                .setLocale("US")
                .setNewCommandTimeout(Duration.ofSeconds(60))

        config.platformVersion?.let { caps.setPlatformVersion(it) }
        return caps
    }
}

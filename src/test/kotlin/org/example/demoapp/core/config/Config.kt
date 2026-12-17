package org.example.demoapp.core.config

import java.io.File
import java.time.Duration
import java.util.Properties

/**
 * Test settings from config.properties.
 * An environment variable overrides a value. Example: appium.url -> APPIUM_URL.
 */
object Config {
    private const val FILE = "/config.properties"

    private val properties =
        Properties().apply {
            val stream =
                Config::class.java.getResourceAsStream(FILE)
                    ?: error("$FILE not found on the classpath")
            stream.use { load(it) }
        }

    val appiumUrl: String = get("appium.url")

    // Android
    val deviceName: String = get("device.name")
    val platformVersion: String? = getOrNull("platform.version")
    val appPath: String = File(get("app.path")).absolutePath
    val appPackage: String = get("app.package")
    val appStartActivity: String = get("app.startActivity")

    // Timeouts
    val explicitTimeout: Duration = Duration.ofSeconds(getLong("timeout.explicit.seconds"))
    val readTimeout: Duration = Duration.ofMillis(getLong("timeout.read.millis"))
    val assertionTimeout: Duration = Duration.ofSeconds(getLong("timeout.assertion.seconds"))

    private fun get(key: String): String = getOrNull(key) ?: error("Missing config value: $key")

    private fun getLong(key: String): Long =
        get(key).toLongOrNull() ?: error("Config value $key must be a whole number, but is '${get(key)}'")

    /** Returns null when the value is not set or is empty. */
    private fun getOrNull(key: String): String? {
        val envName = key.uppercase().replace('.', '_')
        return System.getenv(envName)?.takeIf { it.isNotBlank() }
            ?: properties.getProperty(key)?.takeIf { it.isNotBlank() }
    }
}

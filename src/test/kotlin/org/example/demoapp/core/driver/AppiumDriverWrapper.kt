package org.example.demoapp.core.driver

import io.appium.java_client.android.AndroidDriver
import org.example.demoapp.core.config.Config
import org.openqa.selenium.By
import org.openqa.selenium.NoSuchElementException
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import org.slf4j.LoggerFactory

/** Provides Appium operations for screens and components. */
class AppiumDriverWrapper(
    private val appiumDriver: AndroidDriver,
    config: Config,
) {
    enum class ScrollDirection {
        UP,
        DOWN,
    }

    private val log = LoggerFactory.getLogger(AppiumDriverWrapper::class.java)
    private val wait = WebDriverWait(appiumDriver, config.explicitTimeout)

    // Explicit waits: find and enterText wait for visibility. Tap also waits for the view to be enabled.

    fun find(by: By): WebElement {
        log.info("Find visible element {}", by)
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by))
    }

    fun tap(by: By) {
        log.info("Tap {}", by)
        wait.until(ExpectedConditions.elementToBeClickable(by)).click()
    }

    fun enterText(
        by: By,
        text: String,
    ) {
        log.info("Enter '{}' in {}", text, by)
        find(by).run {
            clear()
            sendKeys(text)
        }
    }

    // Scrolling: the swipe limit and the page boundary replace the explicit timeout.

    /** Checks for a visible match before the first swipe and after each swipe. */
    fun scrollTo(
        by: By,
        maxSwipes: Int = 5,
        direction: ScrollDirection = ScrollDirection.DOWN,
    ) {
        require(maxSwipes >= 0) { "maxSwipes must not be negative" }
        var swipes = 0
        var canScroll = true
        while (appiumDriver.findElements(by).none { it.isDisplayed }) {
            if (!canScroll || swipes >= maxSwipes) {
                val reason = if (canScroll) "swipe limit reached" else "cannot scroll further"
                throw NoSuchElementException("$by not visible after $swipes swipes (direction: $direction): $reason")
            }
            log.info("Scroll {} to {}", direction, by)
            canScroll = scroll(direction)
            swipes++
        }
    }

    // Immediate reads: no retries. Use eventually in tests when the value can change.

    fun text(by: By): String = appiumDriver.findElement(by).text

    /** Returns null if no matching view is visible. */
    fun textOrNull(by: By): String? = appiumDriver.findElements(by).firstOrNull { it.isDisplayed }?.text

    fun isEnabled(by: By): Boolean = appiumDriver.findElement(by).isEnabled

    fun contentDescription(by: By): String = requireNotNull(appiumDriver.findElement(by).getAttribute("content-desc"))

    private fun scroll(direction: ScrollDirection): Boolean {
        val size = appiumDriver.manage().window().size
        return appiumDriver.executeScript(
            "mobile: scrollGesture",
            mapOf(
                "left" to size.width / 4,
                // Start below the fixed header and catalog title.
                "top" to size.height * 3 / 10,
                "width" to size.width / 2,
                "height" to size.height / 2,
                "direction" to direction.name.lowercase(),
                "percent" to 0.8,
            ),
        ) as Boolean
    }
}

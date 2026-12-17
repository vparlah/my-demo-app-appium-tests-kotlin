package org.example.demoapp.screens.base

import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.components.Header
import org.example.demoapp.screens.components.Menu

abstract class BaseScreen(
    protected val driver: AppiumDriverWrapper,
) {
    val header by lazy { Header(driver) }
    val menu by lazy { Menu(driver) }

    abstract fun waitUntilDisplayed()
}

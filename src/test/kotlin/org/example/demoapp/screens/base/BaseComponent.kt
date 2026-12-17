package org.example.demoapp.screens.base

import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.openqa.selenium.By
import org.openqa.selenium.support.pagefactory.ByChained

abstract class BaseComponent(
    protected val driver: AppiumDriverWrapper,
    private val root: By,
) {
    open fun waitUntilDisplayed() {
        driver.find(root)
    }

    protected fun child(
        first: By,
        vararg descendants: By,
    ): By = ByChained(root, first, *descendants)
}

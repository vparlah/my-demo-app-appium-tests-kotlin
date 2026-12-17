package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.screens.base.BaseScreen
import org.openqa.selenium.By

class ProductDetailsScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val titleLabel = AppiumBy.id("productTV")
    private val productImage = AppiumBy.id("productIV")
    private val priceLabel = AppiumBy.id("priceTV")

    // The selection indicator and the selected color image share a parent.
    private val selectedSwatch =
        By.xpath(
            "//*[@content-desc='Indicates when color is selected']/../*[substring-after(@resource-id, ':id/')='colorIV']",
        )

    private val decreaseButton = AppiumBy.id("minusIV")
    private val quantityLabel = AppiumBy.id("noTV")
    private val increaseButton = AppiumBy.id("plusIV")
    private val addToCartButton = AppiumBy.accessibilityId("Tap to add product to cart")
    private val highlightsHeading = AppiumBy.id("productHeightLightsTV")
    private val descriptionLabel = AppiumBy.id("descTV")

    override fun waitUntilDisplayed() {
        driver.find(addToCartButton)
        driver.find(productImage)
        driver.find(titleLabel)
    }

    fun scrollToHighlights() = driver.scrollTo(descriptionLabel)

    fun selectColor(color: String) = driver.tap(AppiumBy.accessibilityId("$color color"))

    fun decreaseQuantity() = driver.tap(decreaseButton)

    fun increaseQuantity() = driver.tap(increaseButton)

    fun addToCart() = driver.tap(addToCartButton)

    fun name(): String = driver.text(titleLabel)

    fun price(): String = driver.text(priceLabel)

    fun selectedColor(): String = driver.contentDescription(selectedSwatch).removeSuffix(" color")

    fun quantity(): Int = driver.text(quantityLabel).toInt()

    fun isAddToCartEnabled(): Boolean = driver.isEnabled(addToCartButton)

    fun highlightsHeading(): String = driver.text(highlightsHeading)

    fun description(): String = driver.text(descriptionLabel)
}

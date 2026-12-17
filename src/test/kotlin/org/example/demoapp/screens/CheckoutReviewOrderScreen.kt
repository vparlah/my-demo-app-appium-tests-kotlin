package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.core.driver.AppiumDriverWrapper.ScrollDirection
import org.example.demoapp.screens.base.BaseScreen
import org.example.demoapp.screens.components.ProductCard
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.Quotes

class CheckoutReviewOrderScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val reviewHeading = AppiumBy.id("enterShippingAddressTV")
    private val recipientLabel = AppiumBy.id("fullNameTV")
    private val addressLabel = AppiumBy.id("addressTV")
    private val cityLabel = AppiumBy.id("cityTV")
    private val countryLabel = AppiumBy.id("countryTV")
    private val cardholderLabel = AppiumBy.id("cardHolderTV")
    private val cardNumberLabel = AppiumBy.id("cardNumberTV")
    private val expirationLabel = AppiumBy.id("expirationDateTV")
    private val billingAddressLabel = AppiumBy.id("billingAddressTV")
    private val deliveryMethodLabel = AppiumBy.id("dhlTV")
    private val deliveryFeeLabel = AppiumBy.id("amountTV")
    private val arrivalLabel = AppiumBy.id("arrivalTV")
    private val itemCountLabel = AppiumBy.id("itemNumberTV")
    private val totalLabel = AppiumBy.id("totalAmountTV")
    private val placeOrderButton = AppiumBy.accessibilityId("Completes the process of checkout")

    override fun waitUntilDisplayed() {
        driver.find(placeOrderButton)
        driver.find(totalLabel)
    }

    fun scrollToProducts() = driver.scrollTo(reviewHeading, direction = ScrollDirection.UP)

    fun scrollToShippingAddress() = driver.scrollTo(countryLabel)

    fun scrollToPaymentDetails() = driver.scrollTo(billingAddressLabel)

    fun scrollToDelivery() = driver.scrollTo(arrivalLabel)

    fun placeOrder() = driver.tap(placeOrderButton)

    fun productByName(name: String): ProductCard {
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='placeOrderRV']/*"
        val title = ".//*[substring-after(@resource-id, ':id/')='titleTV' and @text=${Quotes.escape(name)}]"
        return ProductCard(driver, By.xpath("$productRowsXPath[$title]"))
    }

    fun productAt(index: Int): ProductCard {
        require(index >= 0) { "Product index must not be negative" }
        val productRowsXPath = "//*[substring-after(@resource-id, ':id/')='placeOrderRV']/*"
        return ProductCard(driver, By.xpath("$productRowsXPath[${index + 1}]"))
    }

    fun recipientName(): String = driver.text(recipientLabel)

    fun streetAddress(): String = driver.text(addressLabel)

    fun cityAndState(): String = driver.text(cityLabel)

    fun countryAndZipCode(): String = driver.text(countryLabel)

    fun cardholderName(): String = driver.text(cardholderLabel)

    fun cardLastFour(): String = driver.text(cardNumberLabel).takeLast(4)

    fun expirationDate(): String = driver.text(expirationLabel).removePrefix("Exp: ")

    fun billingAddress(): String = driver.text(billingAddressLabel)

    fun deliveryMethod(): String = driver.text(deliveryMethodLabel)

    fun deliveryFee(): String = driver.text(deliveryFeeLabel)

    fun estimatedArrival(): String = driver.text(arrivalLabel)

    fun itemCount(): Int = driver.text(itemCountLabel).substringBefore(' ').toInt()

    fun total(): String = driver.text(totalLabel)
}

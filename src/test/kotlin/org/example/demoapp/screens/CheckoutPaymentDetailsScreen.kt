package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.data.PaymentDetails
import org.example.demoapp.screens.base.BaseScreen

class CheckoutPaymentDetailsScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val paymentHeading = AppiumBy.id("enterPaymentMethodTV")
    private val fullNameField = AppiumBy.id("nameET")
    private val cardNumberField = AppiumBy.id("cardNumberET")
    private val expirationDateField = AppiumBy.id("expirationDateET")
    private val securityCodeField = AppiumBy.id("securityCodeET")
    private val sameBillingAddressCheckbox = AppiumBy.id("billingAddressCB")
    private val reviewOrderButton = AppiumBy.id("paymentBtn")

    override fun waitUntilDisplayed() {
        driver.find(paymentHeading)
        driver.find(cardNumberField)
    }

    fun enterFullName(name: String) = driver.enterText(fullNameField, name)

    fun enterCardNumber(number: String) = driver.enterText(cardNumberField, number)

    fun enterExpirationDate(date: String) = driver.enterText(expirationDateField, date)

    fun enterSecurityCode(code: String) = driver.enterText(securityCodeField, code)

    fun toggleSameBillingAddress() = driver.tap(sameBillingAddressCheckbox)

    fun reviewOrder() = driver.tap(reviewOrderButton)

    fun enterPaymentDetails(details: PaymentDetails) {
        enterFullName(details.fullName)
        enterCardNumber(details.cardNumber)
        enterExpirationDate(details.expirationDate)
        enterSecurityCode(details.securityCode)
    }
}

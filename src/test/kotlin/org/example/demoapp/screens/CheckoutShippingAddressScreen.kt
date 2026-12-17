package org.example.demoapp.screens

import io.appium.java_client.AppiumBy
import org.example.demoapp.core.driver.AppiumDriverWrapper
import org.example.demoapp.data.ShippingAddress
import org.example.demoapp.screens.base.BaseScreen

class CheckoutShippingAddressScreen(
    driver: AppiumDriverWrapper,
) : BaseScreen(driver) {
    private val shippingHeading = AppiumBy.id("enterShippingAddressTV")
    private val fullNameField = AppiumBy.id("fullNameET")
    private val addressLine1Field = AppiumBy.id("address1ET")
    private val addressLine2Field = AppiumBy.id("address2ET")
    private val cityField = AppiumBy.id("cityET")
    private val stateField = AppiumBy.id("stateET")
    private val zipCodeField = AppiumBy.id("zipET")
    private val countryField = AppiumBy.id("countryET")
    private val paymentButton = AppiumBy.id("paymentBtn")
    private val fullNameErrorMessage = AppiumBy.id("fullNameErrorTV")
    private val addressLine1ErrorMessage = AppiumBy.id("address1ErrorTV")
    private val cityErrorMessage = AppiumBy.id("cityErrorTV")
    private val zipCodeErrorMessage = AppiumBy.id("zipErrorTV")
    private val countryErrorMessage = AppiumBy.id("countryErrorTV")

    override fun waitUntilDisplayed() {
        driver.find(shippingHeading)
        driver.find(fullNameField)
    }

    fun enterFullName(name: String) = driver.enterText(fullNameField, name)

    fun enterAddressLine1(address: String) = driver.enterText(addressLine1Field, address)

    fun enterAddressLine2(address: String) = driver.enterText(addressLine2Field, address)

    fun enterCity(city: String) = driver.enterText(cityField, city)

    fun enterState(state: String) = driver.enterText(stateField, state)

    fun enterZipCode(zipCode: String) = driver.enterText(zipCodeField, zipCode)

    fun enterCountry(country: String) = driver.enterText(countryField, country)

    fun proceedToPayment() = driver.tap(paymentButton)

    fun enterShippingAddress(address: ShippingAddress) {
        enterFullName(address.fullName)
        enterAddressLine1(address.addressLine1)
        enterAddressLine2(address.addressLine2)
        enterCity(address.city)
        enterState(address.state)
        enterZipCode(address.zipCode)
        enterCountry(address.country)
    }

    fun fullNameError(): String? = driver.textOrNull(fullNameErrorMessage)

    fun addressLine1Error(): String? = driver.textOrNull(addressLine1ErrorMessage)

    fun cityError(): String? = driver.textOrNull(cityErrorMessage)

    fun zipCodeError(): String? = driver.textOrNull(zipCodeErrorMessage)

    fun countryError(): String? = driver.textOrNull(countryErrorMessage)
}

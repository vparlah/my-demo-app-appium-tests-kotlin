package org.example.demoapp.screens

import org.example.demoapp.core.driver.AppiumDriverWrapper

/** Creates each screen on first use. */
class App(
    driver: AppiumDriverWrapper,
) {
    val productsScreen by lazy { ProductsScreen(driver) }
    val productDetailsScreen by lazy { ProductDetailsScreen(driver) }
    val cartScreen by lazy { CartScreen(driver) }
    val checkoutShippingAddressScreen by lazy { CheckoutShippingAddressScreen(driver) }
    val checkoutPaymentDetailsScreen by lazy { CheckoutPaymentDetailsScreen(driver) }
    val checkoutReviewOrderScreen by lazy { CheckoutReviewOrderScreen(driver) }
    val checkoutCompleteScreen by lazy { CheckoutCompleteScreen(driver) }
    val loginScreen by lazy { LoginScreen(driver) }
}

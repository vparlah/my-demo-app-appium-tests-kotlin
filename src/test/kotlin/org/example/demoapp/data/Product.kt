package org.example.demoapp.data

import java.math.BigDecimal

data class Product(
    val name: String,
    val price: BigDecimal,
    val quantity: Int,
)

// The app has a fixed catalog. These values must match the app.
object TestProducts {
    val backpack = Product("Sauce Labs Backpack", BigDecimal("29.99"), quantity = 1)
    val orangeBackpack = Product("Sauce Labs Backpack (orange)", BigDecimal("29.99"), quantity = 1)
}

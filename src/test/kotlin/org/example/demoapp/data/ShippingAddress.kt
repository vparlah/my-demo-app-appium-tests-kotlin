package org.example.demoapp.data

data class ShippingAddress(
    val fullName: String,
    val addressLine1: String,
    val city: String,
    val zipCode: String,
    val country: String,
    val addressLine2: String = "",
    val state: String = "",
)

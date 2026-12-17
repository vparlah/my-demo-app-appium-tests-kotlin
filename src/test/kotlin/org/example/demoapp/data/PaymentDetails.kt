package org.example.demoapp.data

data class PaymentDetails(
    val fullName: String,
    val cardNumber: String,
    val expirationDate: String,
    val securityCode: String,
)

package org.example.demoapp.data

data class PaymentDetails(
    val fullName: String,
    val cardNumber: String,
    val expirationDate: String,
    val securityCode: String,
)

// The app accepts any card. This is a standard test card number.
object PaymentDetailsData {
    fun default(cardholderName: String) =
        PaymentDetails(
            fullName = cardholderName,
            cardNumber = "4111111111111111",
            expirationDate = "12/30",
            securityCode = "123",
        )
}

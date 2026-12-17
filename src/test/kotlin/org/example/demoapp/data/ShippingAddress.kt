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

// The app accepts any address.
object ShippingAddressData {
    val default =
        ShippingAddress(
            fullName = "Test User",
            addressLine1 = "123 Example St",
            city = "Boston",
            state = "MA",
            zipCode = "02110",
            country = "United States",
        )
}

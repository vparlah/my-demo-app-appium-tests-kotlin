package org.example.demoapp.core.extensions

import java.math.BigDecimal

// Converts a displayed price, such as "$29.99", to a number.
fun String.parseUsd(): BigDecimal = trim().removePrefix("$").trim().toBigDecimal()

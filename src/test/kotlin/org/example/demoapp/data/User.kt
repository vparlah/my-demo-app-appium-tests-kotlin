package org.example.demoapp.data

data class User(
    val username: String,
    val password: String,
)

// The app has fixed demo users.
object TestUsers {
    val standard = User("bod@example.com", "10203040")
    val lockedOut = User("alice@example.com", "10203040")
}

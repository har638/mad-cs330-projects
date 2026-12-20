package com.example.assignmentq4

// Matches: { "id":1, "name":"...", "email":"...", "address":{ "city":"..." , ...} }
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val address: Address
) {
    data class Address(val city: String)
}

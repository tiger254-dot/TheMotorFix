package com.example.themotorfix.data

data class Mechanic(
    val id: String = "",
    val fullName: String = "",
    val experience: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val rating: Double = 0.0,
    val services: List<String> = emptyList(),
    val profileImageUrl: String = "",

    // New professional fields
    val specialization: String = "",       // e.g., "Engine Repair, Brake Systems"
    val isCertified: Boolean = false   // <-- ADD THIS
)

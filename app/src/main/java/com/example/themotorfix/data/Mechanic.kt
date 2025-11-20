package com.example.themotorfix.data

data class Mechanic(
    val id: String = "",
    val name: String = "",
    val specialty: String = "",
    val experience: Int = 0,
    val rating: Double = 0.0,
    val location: String = "",
    val phone: String = "",
    val profileImage: String? = null,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

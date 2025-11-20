package com.example.themotorfix.models




data class Booking(
    val id: String,
    val mechanicName: String,
    val serviceType: String,
    val date: String,
    val time: String,
    val location: String,
    val vehicle: String,
    val price: String,
    val method: String,

)

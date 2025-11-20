package com.example.themotorfix.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun BookingDetailsScreen(
    navController: NavController,
    bookingId: String?
) {

    // In real app → Fetch from backend using bookingId
    // FOR NOW → Mock data until your API is ready
    val serviceName = "Engine Diagnosis"
    val servicePrice = "Ksh 2,500"
    val clientName = "John Doe"
    val phone = "+254 712 345678"
    val carModel = "Toyota Mark X"
    val date = "20 Feb 2025"
    val time = "2:30 PM"
    val notes = "Car shakes at high speeds"
    val status = "Confirmed"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {

        // TOP APP BAR
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }

            Text(
                text = "Booking Details",
                fontWeight = FontWeight.Bold,
                fontSize = MaterialTheme.typography.headlineSmall.fontSize
            )
        }

        Spacer(modifier = Modifier.height(20.dp))


        // STATUS BADGE
        Box(
            modifier = Modifier
                .align(Alignment.Start)
                .background(Color(0xFF4A4AFF).copy(alpha = 0.1f), CircleShape)
                .padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            Text(text = status, color = Color(0xFF4A4AFF), fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5FF))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                DetailItem("Service", serviceName)
                DetailItem("Price", servicePrice)
                DetailItem("Client", clientName)
                DetailItem("Phone", phone)
                DetailItem("Car Model", carModel)
                DetailItem("Date", date)
                DetailItem("Time", time)
                DetailItem("Notes", notes)
                DetailItem("Booking ID", bookingId ?: "—")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // BUTTON: go back home
        Button(
            onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A4AFF))
        ) {
            Text(
                "Back to Home",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun DetailItem(title: String, value: String) {
    Column {
        Text(title, fontWeight = FontWeight.Light, color = Color.Gray)
        Text(value, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
    }
}

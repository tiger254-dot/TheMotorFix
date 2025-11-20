package com.example.themotorfix.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PromoDetailsScreen(onClose: () -> Unit) {

    // Defensive: keep UI simple and avoid anything that might be null at runtime
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F4F4))
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {

        // -------------------- TOP BAR --------------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "30% off 5 services",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(onClick = onClose) {
                Icon(Icons.Default.Close, contentDescription = "Close")
            }
        }

        Spacer(Modifier.height(20.dp))

        // -------------------- PROMO INFO CARD --------------------
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {

                Text(
                    text = "Applied to your next service",
                    fontSize = 16.sp,
                    color = Color.Black
                )

                Spacer(Modifier.height(20.dp))

                PromoRow("Max discount per service", "KES 500")
                PromoRow("Expiry date", "December 24, 2025")
                PromoRow("Services left", "5 / 5")
            }
        }

        Spacer(Modifier.height(25.dp))

        // -------------------- SECTION HEADER --------------------
        Text(
            text = "Valid for",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(10.dp))

        // -------------------- ELIGIBILITY CARD --------------------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(Modifier.padding(16.dp)) {

                PromoSection("Vehicle Services", listOf(
                    "Engine diagnostics",
                    "Brake repair",
                    "Oil change",
                    "Suspension checks",
                    "AC repair"
                ))

                Spacer(Modifier.height(20.dp))

                PromoSection("Payment Methods", listOf(
                    "M-Pesa",
                    "Airtel Money",
                    "Card",
                    "Cash"
                ))

                Spacer(Modifier.height(20.dp))

                PromoSection("Available Areas", listOf(
                    "Nairobi",
                    "Kiambu",
                    "Thika"
                ))
            }
        }

        Spacer(Modifier.height(30.dp))

        // -------------------- BUTTON --------------------
        Button(
            onClick = { onClose() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A4AFF))
        ) {
            Text(
                text = "Got it!",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PromoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color.Gray)
        Text(text = value, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PromoSection(title: String, items: List<String>) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
    )
    Spacer(Modifier.height(8.dp))

    items.forEach {
        Text(
            text = "• $it",
            fontSize = 14.sp,
            color = Color.DarkGray,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}

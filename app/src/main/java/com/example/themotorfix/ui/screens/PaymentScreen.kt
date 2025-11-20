package com.example.themotorfix.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PaymentScreen(navController: NavController, serviceName: String, servicePrice: String) {
    var selectedPayment by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(
            "Payment",
            fontSize = 24.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Service: $serviceName")
                Text("Price: $servicePrice")
            }
        }

        Text(
            "Select Payment Method",
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
            fontSize = 18.sp
        )
        Spacer(Modifier.height(12.dp))

        PaymentMethodItem(
            title = "Visa **** 1234",
            type = "card",
            selectedPayment = selectedPayment
        ) { selectedPayment = "card" }

        PaymentMethodItem(
            title = "M-Pesa",
            type = "mpesa",
            selectedPayment = selectedPayment
        ) { selectedPayment = "mpesa" }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                navController.navigate(
                    "booking_details?name=$serviceName&price=$servicePrice&method=$selectedPayment"
                )
            },
            enabled = selectedPayment.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Confirm & Pay")
        }
    }
}

@Composable
fun PaymentMethodItem(
    title: String,
    type: String,
    selectedPayment: String,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onSelect() },
        colors = if (selectedPayment == type)
            CardDefaults.cardColors(Color(0xFF4A4AFF))
        else
            CardDefaults.cardColors(Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.Gray, RoundedCornerShape(6.dp))
            )
            Spacer(Modifier.width(12.dp))
            Text(
                title,
                color = if (selectedPayment == type) Color.White else Color.Black
            )
        }
    }
}

package com.example.themotorfix.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.themotorfix.R   // ✅ IMPORTANT: Make sure this import is correct

data class DiagnosticItem(
    val title: String,
    val description: String,
    val price: String,
    val image: Int
)

@Composable
fun DiagnosticScreen(navController: NavController) {

    val diagnostics = listOf(
        DiagnosticItem(
            "Engine Scan",
            "Full OBD-II engine scan for faults and warnings.",
            "KES 2,000",
            R.drawable.engine_check   // ✅ Using your image
        ),
        DiagnosticItem(
            "Battery Test",
            "Battery voltage, health check and charging test.",
            "KES 1,500",
            R.drawable.battery_diag   // ✅ Using your image
        ),
        DiagnosticItem(
            "Brake System Check",
            "ABS sensors, brake fluid and pad wear status.",
            "KES 1,800",
            R.drawable.brake_diag     // ✅ Using your image
        ),
        DiagnosticItem(
            "Sensors & Electronics",
            "ECU, MAF/MAP sensors, wiring and electronic tests.",
            "KES 2,200",
            R.drawable.sensor_diag    // ✅ Using your image
        ),
        DiagnosticItem(
            "Full Diagnostics",
            "Complete vehicle inspection: engine, brakes, battery, sensors.",
            "KES 4,500",
            R.drawable.full_diag      // ✅ Using your image
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {

        Text(
            text = "Vehicle Diagnostics",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(diagnostics) { item ->
                DiagnosticCard(item) {
                    // Example navigation:
                    // navController.navigate("diagnostic_details/${item.title}")
                }
            }
        }
    }
}

@Composable
fun DiagnosticCard(item: DiagnosticItem, onClick: () -> Unit) {

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clickable { onClick() }
    ) {

        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = item.image),
                contentDescription = item.title,
                modifier = Modifier
                    .size(120.dp)
                    .padding(12.dp),
                contentScale = ContentScale.Fit
            )

            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(
                        text = item.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = item.description,
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                Text(
                    text = item.price,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A4AFF)
                )
            }
        }
    }
}

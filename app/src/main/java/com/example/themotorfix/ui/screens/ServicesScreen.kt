package com.example.themotorfix.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.themotorfix.R
import com.example.themotorfix.navigation.ROUTE_BOOKING

data class MechanicService(
    val name: String,
    val price: String,
    val image: Int
)

@Composable
fun ServicesScreen(navController: NavController) {

    val services = listOf(
        MechanicService("Suspension Check", "Ksh 2000", R.drawable.suspension),
        MechanicService("Coolant Flush", "Ksh 1800", R.drawable.coolant),
        MechanicService("Spark Plug Replacement", "Ksh 1500", R.drawable.spark_plug),
        MechanicService("Engine Diagnosis", "Ksh 2500", R.drawable.engine),
        MechanicService("Oil Change", "Ksh 1200", R.drawable.oil),
        MechanicService("Brake Inspection", "Ksh 2200", R.drawable.brake)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
            .padding(16.dp)
    ) {

        Text(
            text = "Mechanic Services",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(4.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(services) { service ->
                ServiceCard(service, navController)
            }
        }
    }
}

@Composable
fun ServiceCard(service: MechanicService, navController: NavController) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .shadow(6.dp, RoundedCornerShape(18.dp))
            .clickable {
                // Navigate to booking page sending service name + price
                navController.navigate(ROUTE_BOOKING.replace("{name}", service.name).replace("{price}", service.price))
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {

        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = service.image),
                contentDescription = service.name,
                modifier = Modifier
                    .height(90.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = service.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF141414),
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = service.price,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF4A4AFF)
            )
        }
    }
}

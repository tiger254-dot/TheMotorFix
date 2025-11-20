package com.example.themotorfix.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.themotorfix.navigation.*

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F4F4))
            .padding(16.dp)
    ) {

        OfferCard(navController)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Let's go to the mechanics.",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        ServiceGrid(navController)

        Spacer(modifier = Modifier.height(20.dp))

        SearchBar(navController)
    }
}

@Composable
fun OfferCard(navController: NavController) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFDDE9FF)),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(ROUTE_PROMO_DETAILS) }
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFF3D5AFE))

            Spacer(Modifier.width(12.dp))

            Column {
                Text("30% off 5 services", fontWeight = FontWeight.Bold)
                Text("View details", color = Color.Gray, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun ServiceGrid(navController: NavController) {

    val items = listOf(
        Triple("Services", "Get assistance", Icons.Default.Build),
        Triple("Garage", "Find workshops", Icons.Default.DriveEta),
        Triple("Diagnostics", "Scan & report", Icons.Default.Description),
        Triple("Mechanics", "Find a mechanic", Icons.Default.People),
        Triple("Store", "Buy spare parts", Icons.Default.ShoppingCart),
        Triple("Account", "Manage your account", Icons.Default.AccountCircle)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.height(330.dp)
    ) {
        items(items) { item ->
            ServiceItem(
                title = item.first,
                subtitle = item.second,
                icon = item.third
            ) {
                when (item.first) {
                    "Services" -> navController.navigate(ROUTE_SERVICES)
                    "Garage" -> navController.navigate(ROUTE_GARAGE)
                    "Diagnostics" -> navController.navigate(ROUTE_DIAGNOSTICS)
                    "Mechanics" -> navController.navigate(ROUTE_MECHANICS)
                    "Store" -> navController.navigate(ROUTE_STORE)
                    "Account" -> navController.navigate(ROUTE_ACCOUNT)
                }
            }
        }
    }
}

@Composable
fun SearchBar(navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
            .clickable { navController.navigate(ROUTE_CAR_PROBLEM) },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(3.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray
            )

            Spacer(Modifier.width(12.dp))

            Text(
                text = "What's wrong with my car?",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }
    }
}

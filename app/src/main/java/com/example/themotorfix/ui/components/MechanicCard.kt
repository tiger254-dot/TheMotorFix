package com.example.themotorfix.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.themotorfix.data.Mechanic
import androidx.navigation.NavController

@Composable
fun MechanicCard(mechanic: Mechanic, navController: NavController, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                // Navigate to mechanic detail screen with ID
                navController.navigate("mechanicProfile/${mechanic.id}")
            },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            Image(
                painter = rememberAsyncImagePainter(mechanic.profileImageUrl),
                contentDescription = mechanic.fullName,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = mechanic.fullName, style = MaterialTheme.typography.titleMedium)
                Text(text = "Experience: ${mechanic.experience} yrs", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Services: ${mechanic.services.joinToString()}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

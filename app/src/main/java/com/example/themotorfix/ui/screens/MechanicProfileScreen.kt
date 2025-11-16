package com.example.themotorfix.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.themotorfix.data.Mechanic

@Composable
fun MechanicProfileScreen(mechanic: Mechanic) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(mechanic.fullName, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Image(painter = rememberAsyncImagePainter(mechanic.profileImageUrl), contentDescription = null, modifier = Modifier.fillMaxWidth().height(220.dp))
        Spacer(Modifier.height(8.dp))
        Text("Experience: ${mechanic.experience}")
        Text("Services: ${mechanic.services.joinToString(", ")}")
    }
}

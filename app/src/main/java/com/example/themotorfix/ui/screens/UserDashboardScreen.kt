package com.example.themotorfix.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.themotorfix.data.FirestoreService
import com.example.themotorfix.data.Mechanic
import kotlinx.coroutines.launch

@Composable
fun UserDashboardScreen(navController: NavController) {
    var mechanics by remember { mutableStateOf(listOf<Mechanic>()) }
    var loading by remember { mutableStateOf(true) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            mechanics = FirestoreService.getMechanics()
            loading = false
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Text("Available Mechanics", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        if (loading) {
            CircularProgressIndicator()
        } else if (mechanics.isEmpty()) {
            Text("No mechanics available yet.")
        } else {
            LazyColumn {
                items(mechanics) { m ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                navController.currentBackStackEntry?.savedStateHandle?.set("mechanicId", m.id)
                                navController.navigate("mechanicProfile/${m.id}")
                            },
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(modifier = Modifier.padding(12.dp)) {
                            Image(
                                painter = rememberAsyncImagePainter(m.profileImageUrl),
                                contentDescription = "Mechanic Profile",
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(m.fullName, style = MaterialTheme.typography.titleMedium)
                                Text("Experience: ${m.experience}")
                                Text("Specialization: ${m.specialization}")
                                Text("Certified: ${if (m.certified) "✅ Yes" else "❌ No"}")
                                Text("Rating: ${m.rating}")
                            }
                        }
                    }
                }
            }
        }
    }
}

package com.example.themotorfix.ui.screens

import androidx.compose.foundation.Image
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MechanicProfileScreenWrapper(navController: NavController) {
    var mechanics by remember { mutableStateOf(listOf<Mechanic>()) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            mechanics = FirestoreService.getMechanics()
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Mechanics") }) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {
            items(mechanics) { m ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(modifier = Modifier.padding(12.dp)) {
                        Image(
                            painter = rememberAsyncImagePainter(m.profileImageUrl),
                            contentDescription = "Mechanic Image",
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(m.fullName, style = MaterialTheme.typography.titleMedium)
                            Text("Experience: ${m.experience}")
                            Text("Specialization: ${m.specialization}")
                            Text("Certified: ${if (m.certified) "✅ Yes" else "❌ No"}")
                            Text("Rating: ${m.rating}")

                            Spacer(modifier = Modifier.height(4.dp))
                            if (m.services.isNotEmpty()) {
                                Text("Services Offered:", style = MaterialTheme.typography.labelMedium)
                                m.services.forEach { s ->
                                    Text("- $s", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

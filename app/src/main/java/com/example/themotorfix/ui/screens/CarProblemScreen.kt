package com.example.themotorfix.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.themotorfix.navigation.ROUTE_DIAGNOSTICS
import com.example.themotorfix.navigation.ROUTE_GARAGE
import com.example.themotorfix.navigation.ROUTE_MECHANICS
import com.example.themotorfix.navigation.ROUTE_SERVICES

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarProblemScreen(navController: NavController) {
    var problemDescription by remember { mutableStateOf("") }
    val commonProblems = listOf("Engine won't start", "Strange noise", "Shaking", "Warning light", "Brakes", "Oil")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("What's wrong with your car?", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it)
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    value = problemDescription,
                    onValueChange = { problemDescription = it },
                    label = { Text("Describe the problem...") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 5
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Or select a common problem:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(commonProblems) { problem ->
                        Button(onClick = { problemDescription = problem }) {
                            Text(problem)
                        }
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        diagnoseProblem(navController, problemDescription)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = problemDescription.isNotBlank()
                ) {
                    Text("Get Help")
                }
            }
        }
    )
}

private fun diagnoseProblem(navController: NavController, description: String) {
    val lowercasedDescription = description.lowercase()
    when {
        "brake" in lowercasedDescription || "squeaking" in lowercasedDescription -> {
            navController.navigate(ROUTE_SERVICES)
        }
        "engine" in lowercasedDescription || "warning light" in lowercasedDescription -> {
            navController.navigate(ROUTE_DIAGNOSTICS)
        }
        "noise" in lowercasedDescription || "shaking" in lowercasedDescription -> {
            navController.navigate(ROUTE_MECHANICS)
        }
        else -> {
            navController.navigate(ROUTE_GARAGE)
        }
    }
}

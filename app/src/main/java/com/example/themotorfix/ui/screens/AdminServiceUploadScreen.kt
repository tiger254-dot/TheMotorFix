package com.example.themotorfix.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.themotorfix.data.FirestoreService
import com.example.themotorfix.data.Mechanic
import com.example.themotorfix.data.ServiceItem
import kotlinx.coroutines.launch
import timber.log.Timber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminServiceUploadScreen(navController: NavController) {
    val scope = rememberCoroutineScope()

    var serviceName by remember { mutableStateOf("") }
    var servicePrice by remember { mutableStateOf("") }
    var serviceDescription by remember { mutableStateOf("") }
    var selectedMechanic by remember { mutableStateOf<Mechanic?>(null) }
    var mechanics by remember { mutableStateOf<List<Mechanic>>(emptyList()) }

    var uploading by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }

    // Load mechanics on start
    LaunchedEffect(Unit) {
        mechanics = FirestoreService.getMechanics()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Add Service",
            style = MaterialTheme.typography.headlineMedium
        )

        // Mechanic Dropdown
        ExposedDropdownMenuBox(
            expanded = selectedMechanic == null,
            onExpandedChange = {}
        ) {
            TextField(
                value = selectedMechanic?.fullName ?: "Select Mechanic",
                onValueChange = {},
                readOnly = true,
                label = { Text("Mechanic") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(false) }
            )
            ExposedDropdownMenu(
                expanded = true,
                onDismissRequest = { /* close */ }
            ) {
                mechanics.forEach { mechanic ->
                    DropdownMenuItem(
                        text = { Text(mechanic.fullName) },
                        onClick = { selectedMechanic = mechanic }
                    )
                }
            }
        }

        // Service Name
        OutlinedTextField(
            value = serviceName,
            onValueChange = { serviceName = it },
            label = { Text("Service Name") },
            leadingIcon = { Icon(Icons.Default.Check, contentDescription = null) },
            modifier = Modifier.fillMaxWidth()
        )

        // Service Price
        OutlinedTextField(
            value = servicePrice,
            onValueChange = { servicePrice = it },
            label = { Text("Price") },
            leadingIcon = { Icon(Icons.Default.Info, contentDescription = "Price") }, // replace AttachMoney with Info
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Service Description
        OutlinedTextField(
            value = serviceDescription,
            onValueChange = { serviceDescription = it },
            label = { Text("Description") },
            leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 5
        )

        Button(
            onClick = {
                if (selectedMechanic != null && serviceName.isNotBlank() && servicePrice.isNotBlank()) {
                    uploading = true
                    scope.launch {
                        try {
                            val service = ServiceItem(
                                id = "",
                                name = serviceName,
                                description = serviceDescription,
                                price = servicePrice.toDouble()
                            )
                            val success = FirestoreService.addServiceToMechanic(
                                selectedMechanic!!.id,
                                service
                            )
                            if (success) {
                                successMessage = "Service added successfully!"
                                serviceName = ""
                                servicePrice = ""
                                serviceDescription = ""
                                selectedMechanic = null
                            }
                        } catch (e: Exception) {
                            Timber.e(e)
                        } finally {
                            uploading = false
                        }
                    }
                }
            },
            enabled = !uploading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (uploading) "Uploading..." else "Add Service")
        }

        if (successMessage.isNotEmpty()) {
            Text(
                text = successMessage,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

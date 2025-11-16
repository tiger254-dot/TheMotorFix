package com.example.themotorfix.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.themotorfix.data.FirestoreService
import com.example.themotorfix.data.Product
import com.example.themotorfix.ui.components.ProductCard
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreScreen(navController: NavController) {

    var products by remember { mutableStateOf(listOf<Product>()) }
    var isLoading by remember { mutableStateOf(true) }
    var hasError by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    // Fetch store products
    LaunchedEffect(Unit) {
        scope.launch {
            try {
                products = FirestoreService.getProducts()
            } catch (e: Exception) {
                hasError = true
            }
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Store") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            // Loading Screen
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(androidx.compose.ui.Alignment.Center)
                )
                return@Box
            }

            // Error Screen
            if (hasError) {
                Text(
                    "Failed to load products. Try again later.",
                    modifier = Modifier.align(androidx.compose.ui.Alignment.Center)
                )
                return@Box
            }

            // Empty state
            if (products.isEmpty()) {
                Text(
                    "No products available yet.",
                    modifier = Modifier.align(androidx.compose.ui.Alignment.Center)
                )
                return@Box
            }

            // Product list
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(products) { product ->
                    ProductCard(
                        product = product,
                        navController = navController
                    )
                }
            }
        }
    }
}

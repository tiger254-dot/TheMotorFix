package com.example.themotorfix.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.themotorfix.data.Product

@Composable
fun ProductDetailScreenWrapper(
    navController: NavHostController
) {
    val product = navController
        .previousBackStackEntry
        ?.savedStateHandle
        ?.get<Product>("product")

    product?.let {
        ProductDetailScreen(product = it)
    }
}


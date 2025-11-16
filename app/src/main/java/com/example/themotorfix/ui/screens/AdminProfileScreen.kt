package com.example.themotorfix.ui.screens

import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.themotorfix.data.FirestoreService
import com.example.themotorfix.data.Mechanic
import com.example.themotorfix.data.StorageService
import kotlinx.coroutines.launch

@Composable
fun AdminProfileScreen(navController: NavController) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var fullName by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var message by remember { mutableStateOf("") }

    val gallery = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> selectedUri = uri }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bmp ->
        bmp?.let {
            val uri = MediaStore.Images.Media.insertImage(ctx.contentResolver, it, "tmp", null)
            selectedUri = Uri.parse(uri)
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Admin — Upload Mechanic", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(fullName, { fullName = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(experience, { experience = it }, label = { Text("Experience") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Row {
            Button(onClick = { gallery.launch("image/*") }) { Text("Gallery") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { camera.launch(null) }) { Text("Camera") }
        }
        Spacer(Modifier.height(12.dp))
        selectedUri?.let { uri ->
            Button(onClick = {
                scope.launch {
                    try {
                        val url = StorageService.uploadProfileImage(uri)
                        val mech = Mechanic(fullName = fullName, experience = experience, profileImageUrl = url)
                        FirestoreService.saveMechanic(mech)
                        message = "Uploaded"
                        // navigate to dashboard
                        navController.navigate("userDashboard") { popUpTo("adminProfile") { inclusive = true } }
                    } catch (e: Exception) {
                        message = "Upload failed: ${e.message}"
                    }
                }
            }) { Text("Upload Mechanic") }
        }
        if (message.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(message)
        }
    }
}


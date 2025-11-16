package com.example.themotorfix.data

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

object StorageService {
    private val storage = FirebaseStorage.getInstance()

    suspend fun uploadProfileImage(uri: Uri, pathPrefix: String = "mechanic_profiles"): String {
        val ref = storage.reference.child("$pathPrefix/${System.currentTimeMillis()}.jpg")
        ref.putFile(uri).await()
        return ref.downloadUrl.await().toString()
    }
}


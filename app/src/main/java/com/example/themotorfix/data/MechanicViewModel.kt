package com.example.themotorfix.data

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.*

class MechanicViewModel : ViewModel() {

    private val firestore = Firebase.firestore
    private val storage = Firebase.storage.reference

    private val _mechanics = MutableStateFlow<List<Mechanic>>(emptyList())
    val mechanics: StateFlow<List<Mechanic>> = _mechanics

    init {
        listenForMechanicsUpdates()
    }

    private fun listenForMechanicsUpdates() {
        MechanicFirestoreRepository.addMechanicsListener(
            onUpdate = { mechanicsList ->
                _mechanics.value = mechanicsList
            },
            onError = { error ->
                Log.e("MechanicViewModel", "Error listening for mechanics updates", error)
            }
        )
    }

    fun uploadMechanic(
        name: String,
        specialty: String,
        credentials: String,
        location: String,
        imageUri: Uri,
        latitude: Double,
        longitude: Double
    ) {
        viewModelScope.launch {
            val imageRef = storage.child("mechanic_images/${UUID.randomUUID()}")
            imageRef.putFile(imageUri)
                .addOnSuccessListener { 
                    imageRef.downloadUrl.addOnSuccessListener { downloadUrl ->
                        val mechanic = hashMapOf(
                            "name" to name,
                            "specialty" to specialty,
                            "credentials" to credentials,
                            "location" to location,
                            "profileImage" to downloadUrl.toString(),
                            "rating" to 0.0, // Default value
                            "experience" to 0,     // Default value
                            "latitude" to latitude,
                            "longitude" to longitude
                        )

                        firestore.collection("mechanics").add(mechanic)
                    }
                }
                .addOnFailureListener {
                     Log.e("MechanicViewModel", "Image upload failed", it)
                }
        }
    }
}

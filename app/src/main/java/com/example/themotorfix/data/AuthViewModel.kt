package com.example.themotorfix.data

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val _auth = FirebaseAuth.getInstance()
    private val _currentUser = MutableStateFlow(_auth.currentUser)
    val currentUser = _currentUser.asStateFlow()

    fun updateProfile(name: String, email: String, onResult: (Boolean, String?) -> Unit) {
        val changeRequest = UserProfileChangeRequest.Builder()
            .setDisplayName(name)
            .build()

        _currentUser.value?.updateProfile(changeRequest)?.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                _currentUser.value?.updateEmail(email)?.addOnCompleteListener { emailTask ->
                    if (emailTask.isSuccessful) {
                        onResult(true, null)
                    } else {
                        onResult(false, emailTask.exception?.message)
                    }
                }
            } else {
                onResult(false, task.exception?.message)
            }
        }
    }

    fun logout() {
        _auth.signOut()
    }
}

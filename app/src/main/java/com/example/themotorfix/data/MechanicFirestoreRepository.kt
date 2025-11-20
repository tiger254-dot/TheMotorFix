package com.example.themotorfix.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.QuerySnapshot

object MechanicFirestoreRepository {

    private val db by lazy { FirebaseFirestore.getInstance() }
    private const val COLLECTION = "mechanics"

    /**
     * Attaches a realtime listener to the "mechanics" collection.
     * Returns the ListenerRegistration so the caller can remove it when needed.
     *
     * The callback will be invoked with (snapshot, error). If error != null then something
     * went wrong. If snapshot != null it contains the documents.
     */
    fun addMechanicsListener(
        onUpdate: (List<Mechanic>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        return db.collection(COLLECTION)
            .addSnapshotListener { snapshot: QuerySnapshot?, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                val list = snapshot?.documents?.map { doc ->
                    // Defensive parsing to prevent crashes from bad data
                    val experience = when (val exp = doc.get("experience")) {
                        is Number -> exp.toInt()
                        else -> 0
                    }
                    val rating = when (val r = doc.get("rating")) {
                        is Number -> r.toDouble()
                        else -> 0.0
                    }

                    Mechanic(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        specialty = doc.getString("specialty") ?: "",
                        experience = experience,
                        rating = rating,
                        location = doc.getString("location") ?: "",
                        phone = doc.getString("phone") ?: "",
                        profileImage = doc.getString("profileImage"),
                        latitude = doc.getDouble("latitude") ?: 0.0,
                        longitude = doc.getDouble("longitude") ?: 0.0
                    )
                } ?: emptyList()

                onUpdate(list)
            }
    }

    /**
     * Fetch single mechanic document by ID (one-shot).
     */
    fun getMechanicById(
        mechanicId: String,
        onSuccess: (Mechanic) -> Unit,
        onError: (Exception) -> Unit
    ) {
        db.collection(COLLECTION).document(mechanicId).get()
            .addOnSuccessListener { doc ->
                if (doc != null && doc.exists()) {
                    val experience = when (val exp = doc.get("experience")) {
                        is Number -> exp.toInt()
                        else -> 0
                    }
                    val rating = when (val r = doc.get("rating")) {
                        is Number -> r.toDouble()
                        else -> 0.0
                    }

                    val m = Mechanic(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        specialty = doc.getString("specialty") ?: "",
                        experience = experience,
                        rating = rating,
                        location = doc.getString("location") ?: "",
                        phone = doc.getString("phone") ?: "",
                        profileImage = doc.getString("profileImage"),
                        latitude = doc.getDouble("latitude") ?: 0.0,
                        longitude = doc.getDouble("longitude") ?: 0.0
                    )
                    onSuccess(m)
                } else {
                    onError(Exception("Mechanic not found"))
                }
            }
            .addOnFailureListener { e -> onError(e) }
    }
}

package com.example.themotorfix.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import timber.log.Timber

object FirestoreService {

    private val db = FirebaseFirestore.getInstance()

    // ----------------------------
    // MECHANICS
    // ----------------------------
    suspend fun saveMechanic(mechanic: Mechanic) {
        try {
            val docRef = db.collection("mechanics").document()
            val withId = mechanic.copy(id = docRef.id)
            docRef.set(withId).await()
        } catch (e: Exception) {
            Timber.e(e)
        }
    }

    suspend fun getMechanics(): List<Mechanic> {
        return try {
            val snapshot = db.collection("mechanics").get().await()
            snapshot.documents.mapNotNull { it.toObject(Mechanic::class.java) }
        } catch (e: Exception) {
            Timber.e(e)
            emptyList()
        }
    }

    suspend fun getMechanicById(mechanicId: String): Mechanic? {
        return try {
            db.collection("mechanics")
                .document(mechanicId)
                .get()
                .await()
                .toObject(Mechanic::class.java)
        } catch (e: Exception) {
            Timber.e(e)
            null
        }
    }

    // ----------------------------
    // SERVICES (per mechanic)
    // ----------------------------
    suspend fun addServiceToMechanic(mechanicId: String, service: ServiceItem): Boolean {
        return try {
            val docRef = db.collection("mechanics")
                .document(mechanicId)
                .collection("services")
                .document()

            val withId = service.copy(id = docRef.id)
            docRef.set(withId).await()
            true
        } catch (e: Exception) {
            Timber.e(e)
            false
        }
    }

    suspend fun getMechanicServices(mechanicId: String): List<ServiceItem> {
        return try {
            db.collection("mechanics")
                .document(mechanicId)
                .collection("services")
                .get()
                .await()
                .toObjects(ServiceItem::class.java)
        } catch (e: Exception) {
            Timber.e(e)
            emptyList()
        }
    }

    // ----------------------------
    // STORE PRODUCTS
    // ----------------------------
    suspend fun getProducts(): List<Product> {
        return try {
            val snapshot = db.collection("products").get().await()
            snapshot.documents.mapNotNull { it.toObject(Product::class.java) }
        } catch (e: Exception) {
            Timber.e(e)
            emptyList()
        }
    }

    suspend fun saveProduct(product: Product) {
        try {
            val docRef = db.collection("products").document()
            val withId = product.copy(id = docRef.id)
            docRef.set(withId).await()
        } catch (e: Exception) {
            Timber.e(e)
        }
    }

    suspend fun getProductById(productId: String): Product? {
        return try {
            db.collection("products")
                .document(productId)
                .get()
                .await()
                .toObject(Product::class.java)
        } catch (e: Exception) {
            Timber.e(e)
            null
        }
    }
}

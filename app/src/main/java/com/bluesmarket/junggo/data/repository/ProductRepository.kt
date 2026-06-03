package com.bluesmarket.junggo.data.repository

import android.net.Uri
import com.bluesmarket.junggo.data.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) {
    private val productCollection = firestore.collection("products")

    fun getProducts(): Flow<List<Product>> = callbackFlow {
        val subscription = productCollection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val products = snapshot?.toObjects(Product::class.java) ?: emptyList()
                trySend(products)
            }
        awaitClose { subscription.remove() }
    }

    suspend fun addProduct(product: Product, imageUri: Uri?): Result<Unit> = try {
        var finalProduct = product
        if (imageUri != null) {
            val fileName = "products/${System.currentTimeMillis()}.jpg"
            val imageRef = storage.reference.child(fileName)
            imageRef.putFile(imageUri).await()
            val downloadUrl = imageRef.downloadUrl.await().toString()
            finalProduct = product.copy(imageUrl = downloadUrl)
        }
        
        val docRef = productCollection.document()
        productCollection.document(docRef.id).set(finalProduct.copy(id = docRef.id)).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getProduct(productId: String): Product? {
        return productCollection.document(productId).get().await().toObject(Product::class.java)
    }
}

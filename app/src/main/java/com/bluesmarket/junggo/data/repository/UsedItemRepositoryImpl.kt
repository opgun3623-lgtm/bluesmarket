package com.bluesmarket.junggo.data.repository

import com.bluesmarket.junggo.data.model.UsedItem
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UsedItemRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : UsedItemRepository {

    private val itemsCollection = firestore.collection("usedItems")

    override fun getItems(category: String?, onlyAvailable: Boolean): Flow<List<UsedItem>> = callbackFlow {
        var query: Query = itemsCollection.orderBy("createdAt", Query.Direction.DESCENDING)
        
        if (category != null && category != "전체") {
            query = query.whereEqualTo("category", category)
        }
        
        if (onlyAvailable) {
            query = query.whereEqualTo("status", "AVAILABLE")
        }

        val listener = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val items = snapshot?.documents?.mapNotNull { doc ->
                doc.data?.let { UsedItem.fromMap(it).copy(id = doc.id) }
            } ?: emptyList()
            trySend(items)
        }
        awaitClose { listener.remove() }
    }

    override fun getItemById(id: String): Flow<UsedItem?> = callbackFlow {
        val listener = itemsCollection.document(id).addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val item = snapshot?.data?.let { UsedItem.fromMap(it).copy(id = snapshot.id) }
            trySend(item)
        }
        awaitClose { listener.remove() }
    }

    override suspend fun postItem(item: UsedItem): Result<String> = runCatching {
        val docRef = itemsCollection.document()
        val newItem = item.copy(id = docRef.id, createdAt = System.currentTimeMillis())
        docRef.set(newItem.toMap()).await()
        docRef.id
    }

    override suspend fun updateStatus(itemId: String, status: String): Result<Unit> = runCatching {
        itemsCollection.document(itemId).update("status", status).await()
    }

    override suspend fun toggleLike(itemId: String, userId: String): Result<Boolean> = runCatching {
        val likeDoc = firestore.collection("likes").document(userId).collection("items").document(itemId)
        val snapshot = likeDoc.get().await()
        if (snapshot.exists()) {
            likeDoc.delete().await()
            itemsCollection.document(itemId).update("likeCount", FieldValue.increment(-1)).await()
            false
        } else {
            likeDoc.set(mapOf("timestamp" to System.currentTimeMillis())).await()
            itemsCollection.document(itemId).update("likeCount", FieldValue.increment(1)).await()
            true
        }
    }

    override fun getLikedItems(userId: String): Flow<List<String>> = callbackFlow {
        val listener = firestore.collection("likes").document(userId).collection("items")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val likedIds = snapshot?.documents?.map { it.id } ?: emptyList()
                trySend(likedIds)
            }
        awaitClose { listener.remove() }
    }

    override fun searchItems(query: String): Flow<List<UsedItem>> = callbackFlow {
        val listener = itemsCollection
            .whereGreaterThanOrEqualTo("title", query)
            .whereLessThanOrEqualTo("title", query + "\uf8ff")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val items = snapshot?.documents?.mapNotNull { doc ->
                    doc.data?.let { UsedItem.fromMap(it).copy(id = doc.id) }
                } ?: emptyList()
                trySend(items)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun incrementViewCount(itemId: String) {
        try {
            itemsCollection.document(itemId).update("viewCount", FieldValue.increment(1)).await()
        } catch (e: Exception) {
            // Error ignored
        }
    }
}

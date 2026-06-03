package com.bluesmarket.junggo.data.repository

import com.bluesmarket.junggo.data.model.UsedItem
import kotlinx.coroutines.flow.Flow

interface UsedItemRepository {
    fun getItems(
        category: String? = null,
        onlyAvailable: Boolean = false
    ): Flow<List<UsedItem>>
    
    fun getItemById(id: String): Flow<UsedItem?>
    
    suspend fun postItem(item: UsedItem): Result<String>
    
    suspend fun updateStatus(
        itemId: String, 
        status: String
    ): Result<Unit>
    
    suspend fun toggleLike(
        itemId: String, 
        userId: String
    ): Result<Boolean>
    
    fun getLikedItems(userId: String): Flow<List<String>>
    
    fun searchItems(query: String): Flow<List<UsedItem>>
    
    suspend fun incrementViewCount(itemId: String)
}

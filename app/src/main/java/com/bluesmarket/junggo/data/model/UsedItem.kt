package com.bluesmarket.junggo.data.model

data class UsedItem(
    val id: String = "",
    val title: String = "",
    val price: Long = 0L,
    val isFree: Boolean = false,
    val isPriceNegotiable: Boolean = false,
    val category: String = "",
    val condition: String = "",
    val status: String = "AVAILABLE",
    val description: String = "",
    val imageUrls: List<String> = emptyList(),
    val tags: List<String> = emptyList(),
    val location: String = "",
    val sellerId: String = "",
    val sellerName: String = "",
    val sellerAvatar: String = "",
    val sellerTemperature: Float = 36.5f,
    val viewCount: Int = 0,
    val likeCount: Int = 0,
    val chatCount: Int = 0,
    val createdAt: Long = 0L
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "id" to id,
            "title" to title,
            "price" to price,
            "isFree" to isFree,
            "isPriceNegotiable" to isPriceNegotiable,
            "category" to category,
            "condition" to condition,
            "status" to status,
            "description" to description,
            "imageUrls" to imageUrls,
            "tags" to tags,
            "location" to location,
            "sellerId" to sellerId,
            "sellerName" to sellerName,
            "sellerAvatar" to sellerAvatar,
            "sellerTemperature" to sellerTemperature,
            "viewCount" to viewCount,
            "likeCount" to likeCount,
            "chatCount" to chatCount,
            "createdAt" to createdAt
        )
    }

    companion object {
        fun fromMap(map: Map<String, Any?>): UsedItem {
            return UsedItem(
                id = map["id"] as? String ?: "",
                title = map["title"] as? String ?: "",
                price = (map["price"] as? Long) ?: 0L,
                isFree = map["isFree"] as? Boolean ?: false,
                isPriceNegotiable = map["isPriceNegotiable"] as? Boolean ?: false,
                category = map["category"] as? String ?: "",
                condition = map["condition"] as? String ?: "",
                status = map["status"] as? String ?: "AVAILABLE",
                description = map["description"] as? String ?: "",
                imageUrls = (map["imageUrls"] as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
                tags = (map["tags"] as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
                location = map["location"] as? String ?: "",
                sellerId = map["sellerId"] as? String ?: "",
                sellerName = map["sellerName"] as? String ?: "",
                sellerAvatar = map["sellerAvatar"] as? String ?: "",
                sellerTemperature = (map["sellerTemperature"] as? Double)?.toFloat() ?: 36.5f,
                viewCount = (map["viewCount"] as? Long)?.toInt() ?: 0,
                likeCount = (map["likeCount"] as? Long)?.toInt() ?: 0,
                chatCount = (map["chatCount"] as? Long)?.toInt() ?: 0,
                createdAt = (map["createdAt"] as? Long) ?: 0L
            )
        }
    }
}

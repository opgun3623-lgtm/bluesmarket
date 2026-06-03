package com.bluesmarket.junggo.data.model

import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Product(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val price: Long = 0,
    val imageUrl: String = "",
    val sellerId: String = "",
    val sellerName: String = "",
    val category: String = "기타",
    val location: String = "",
    @ServerTimestamp
    val timestamp: Date? = null
)

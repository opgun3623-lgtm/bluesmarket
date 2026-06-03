package com.bluesmarket.junggo.data.model

enum class ItemCategory(val label: String, val emoji: String) {
    ALL("전체", ""),
    ELECTRONICS("전자기기", "📱"),
    CLOTHING("의류", "👕"),
    FURNITURE("가구", "🪑"),
    SPORTS("스포츠", "⚽"),
    BOOKS("도서", "📚"),
    FOOD("식품", "🥭"),
    VEHICLE("차량", "🏍️"),
    ETC("기타", "📦")
}

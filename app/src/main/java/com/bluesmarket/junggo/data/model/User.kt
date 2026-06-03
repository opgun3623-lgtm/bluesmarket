package com.bluesmarket.junggo.data.model

data class User(
    val uid: String = "",
    val nickname: String = "",
    val phone: String = "",
    val avatar: String = "",
    val temperature: Float = 36.5f,
    val createdAt: Long = 0L
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "uid" to uid,
            "nickname" to nickname,
            "phone" to phone,
            "avatar" to avatar,
            "temperature" to temperature,
            "createdAt" to createdAt
        )
    }

    companion object {
        fun fromMap(map: Map<String, Any?>): User {
            return User(
                uid = map["uid"] as? String ?: "",
                nickname = map["nickname"] as? String ?: "",
                phone = map["phone"] as? String ?: "",
                avatar = map["avatar"] as? String ?: "",
                temperature = (map["temperature"] as? Double)?.toFloat() ?: 36.5f,
                createdAt = (map["createdAt"] as? Long) ?: 0L
            )
        }
    }
}

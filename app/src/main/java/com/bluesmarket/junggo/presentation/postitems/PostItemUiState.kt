package com.bluesmarket.junggo.presentation.postitems

import android.net.Uri

data class PostItemUiState(
    val title: String = "",
    val price: String = "",
    val isFree: Boolean = false,
    val isPriceNegotiable: Boolean = false,
    val category: String = "",
    val condition: String = "",
    val description: String = "",
    val location: String = "즈엉동 · 푸꾸옥",
    val imageUris: List<Uri> = emptyList(),
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

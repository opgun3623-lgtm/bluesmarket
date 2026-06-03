package com.bluesmarket.junggo.presentation.itemdetail

import com.bluesmarket.junggo.data.model.UsedItem

data class ItemDetailUiState(
    val item: UsedItem? = null,
    val isLoading: Boolean = false,
    val isLiked: Boolean = false,
    val error: String? = null
)

package com.bluesmarket.junggo.presentation.usedmarket

import com.bluesmarket.junggo.data.model.UsedItem

data class UsedMarketUiState(
    val items: List<UsedItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedCategory: String = "전체",
    val onlyAvailable: Boolean = true,
    val likedItemIds: Set<String> = emptySet()
)

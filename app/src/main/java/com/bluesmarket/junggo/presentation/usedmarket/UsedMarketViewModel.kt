package com.bluesmarket.junggo.presentation.usedmarket

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bluesmarket.junggo.data.repository.UsedItemRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsedMarketViewModel @Inject constructor(
    private val repository: UsedItemRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow(UsedMarketUiState())
    val uiState: StateFlow<UsedMarketUiState> = _uiState.asStateFlow()

    private var itemsJob: Job? = null

    init {
        loadItems()
        observeLikedItems()
    }

    private fun loadItems() {
        itemsJob?.cancel()
        itemsJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getItems(
                category = if (_uiState.value.selectedCategory == "전체") null else _uiState.value.selectedCategory,
                onlyAvailable = _uiState.value.onlyAvailable
            ).catch { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }.collect { items ->
                _uiState.update { it.copy(items = items, isLoading = false, error = null) }
            }
        }
    }

    private fun observeLikedItems() {
        val userId = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            repository.getLikedItems(userId).collect { likedIds ->
                _uiState.update { it.copy(likedItemIds = likedIds.toSet()) }
            }
        }
    }

    fun selectCategory(category: String) {
        if (_uiState.value.selectedCategory != category) {
            _uiState.update { it.copy(selectedCategory = category) }
            loadItems()
        }
    }

    fun toggleOnlyAvailable() {
        _uiState.update { it.copy(onlyAvailable = !it.onlyAvailable) }
        loadItems()
    }

    fun toggleLike(itemId: String) {
        val userId = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            repository.toggleLike(itemId, userId)
        }
    }

    fun refresh() {
        loadItems()
    }
}

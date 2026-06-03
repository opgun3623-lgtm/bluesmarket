package com.bluesmarket.junggo.presentation.itemdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bluesmarket.junggo.data.repository.UsedItemRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    private val repository: UsedItemRepository,
    private val auth: FirebaseAuth,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val itemId: String = checkNotNull(savedStateHandle["itemId"])
    
    private val _uiState = MutableStateFlow(ItemDetailUiState())
    val uiState: StateFlow<ItemDetailUiState> = _uiState.asStateFlow()

    init {
        loadItem()
        observeLikeStatus()
        incrementView()
    }

    private fun loadItem() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getItemById(itemId).collect { item ->
                if (item != null) {
                    _uiState.update { it.copy(item = item, isLoading = false, error = null) }
                } else {
                    _uiState.update { it.copy(isLoading = false, error = "상품을 찾을 수 없습니다.") }
                }
            }
        }
    }

    private fun observeLikeStatus() {
        val userId = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            repository.getLikedItems(userId).collect { likedIds ->
                _uiState.update { it.copy(isLiked = likedIds.contains(itemId)) }
            }
        }
    }

    fun toggleLike() {
        val userId = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            repository.toggleLike(itemId, userId)
        }
    }

    private fun incrementView() {
        viewModelScope.launch {
            repository.incrementViewCount(itemId)
        }
    }
}

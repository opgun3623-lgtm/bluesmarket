package com.bluesmarket.junggo.presentation.postitems

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bluesmarket.junggo.data.model.UsedItem
import com.bluesmarket.junggo.data.repository.UsedItemRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostItemViewModel @Inject constructor(
    private val repository: UsedItemRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow(PostItemUiState())
    val uiState: StateFlow<PostItemUiState> = _uiState.asStateFlow()

    fun updateTitle(title: String) {
        _uiState.update { it.copy(title = title) }
    }

    fun updatePrice(price: String) {
        _uiState.update { it.copy(price = price) }
    }

    fun setFree(isFree: Boolean) {
        _uiState.update { it.copy(isFree = isFree, price = if (isFree) "0" else it.price) }
    }

    fun selectCategory(cat: String) {
        _uiState.update { it.copy(category = cat) }
    }

    fun selectCondition(cond: String) {
        _uiState.update { it.copy(condition = cond) }
    }

    fun updateDescription(desc: String) {
        _uiState.update { it.copy(description = desc) }
    }

    fun addImage(uri: Uri) {
        _uiState.update { it.copy(imageUris = it.imageUris + uri) }
    }

    fun removeImage(index: Int) {
        _uiState.update { it.copy(imageUris = it.imageUris.toMutableList().apply { removeAt(index) }) }
    }

    fun submit() {
        val currentUser = auth.currentUser ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            val item = UsedItem(
                title = _uiState.value.title,
                price = _uiState.value.price.toLongOrNull() ?: 0L,
                isFree = _uiState.value.isFree,
                category = _uiState.value.category,
                condition = _uiState.value.condition,
                description = _uiState.value.description,
                location = _uiState.value.location,
                sellerId = currentUser.uid,
                sellerName = currentUser.displayName ?: "익명",
                sellerAvatar = currentUser.photoUrl?.toString() ?: ""
            )

            val result = repository.postItem(item)
            if (result.isSuccess) {
                _uiState.update { it.copy(isLoading = false, isSuccess = true) }
            } else {
                _uiState.update { it.copy(isLoading = false, error = result.exceptionOrNull()?.message) }
            }
        }
    }
}

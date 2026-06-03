package com.bluesmarket.junggo.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bluesmarket.junggo.data.model.Product
import com.bluesmarket.junggo.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProductListState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _productListState = MutableStateFlow(ProductListState())
    val productListState: StateFlow<ProductListState> = _productListState.asStateFlow()

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            _productListState.value = _productListState.value.copy(isLoading = true)
            repository.getProducts().collect { products ->
                _productListState.value = ProductListState(products = products, isLoading = false)
            }
        }
    }

    suspend fun getProduct(productId: String): Product? {
        return repository.getProduct(productId)
    }

    fun addProduct(
        title: String,
        description: String,
        price: Long,
        category: String,
        imageUri: Uri?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            val product = Product(
                title = title,
                description = description,
                price = price,
                category = category,
                sellerName = "테스트 유저" // 임시
            )
            val result = repository.addProduct(product, imageUri)
            if (result.isSuccess) {
                onSuccess()
            } else {
                onError(result.exceptionOrNull()?.message ?: "알 수 없는 오류")
            }
        }
    }
}

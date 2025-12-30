package com.example.firstapplication.ui.fragments.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapplication.data.models.ProductDto
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.usecases.GetProductsByIdUseCase
import com.example.firstapplication.ui.models.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class ProductDetailViewModel(
    private val getProductByIdUseCase: GetProductsByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<Product>>(UiState.Loading)
    val state = _state.asStateFlow()

    fun loadProductById(id: Int) {
        viewModelScope.launch {
            val product = getProductByIdUseCase(id)
            _state.value = UiState.Success(product)
        }
    }
}
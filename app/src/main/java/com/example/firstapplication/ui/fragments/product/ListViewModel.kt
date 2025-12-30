package com.example.firstapplication.ui.fragments.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.usecases.AddToCartUseCase
import com.example.firstapplication.domain.usecases.GetProductsUseCase
import com.example.firstapplication.ui.models.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val addToCartUseCase: AddToCartUseCase
): ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Product>>> = _state.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try{
                val products = getProductsUseCase()
                _state.value = UiState.Success(products)
            }catch (e:Exception) {
                _state.value = UiState.Error(e.message ?: "")
            }
        }
    }

    fun addToCart(product: Product){
        viewModelScope.launch {
            addToCartUseCase(product)
        }
    }

}
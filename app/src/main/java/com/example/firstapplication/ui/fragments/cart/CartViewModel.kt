package com.example.firstapplication.ui.fragments.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.usecases.AddToCartUseCase
import com.example.firstapplication.domain.usecases.CheckOutUseCase
import com.example.firstapplication.domain.usecases.ClearCartUseCase
import com.example.firstapplication.domain.usecases.GetCartItemUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class CartViewModel (
    private val getCartItemUseCase: GetCartItemUseCase,
    private val checkOutUseCase: CheckOutUseCase,
    private val clearCartUseCase: ClearCartUseCase,
    private val addToCartUseCase: AddToCartUseCase
): ViewModel() {

    val items = getCartItemUseCase()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val total = items.map { list ->
        list.sumOf {
            val price = it.product.price
            price * it.quantity
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    fun addToCart(product: Product){
        viewModelScope.launch {
            addToCartUseCase(product)
        }
    }
    fun clearCart(){
        viewModelScope.launch {
            clearCartUseCase()
        }
    }
    fun checkout(){
        viewModelScope.launch {
            val result = checkOutUseCase()
            result.onSuccess {
                clearCartUseCase()
            }.onFailure {

            }
        }
    }

}
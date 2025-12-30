package com.example.firstapplication.data.repository

import com.example.firstapplication.data.datasource.StoreApi
import com.example.firstapplication.data.models.CartProductDto
import com.example.firstapplication.data.models.CartRequestDto
import com.example.firstapplication.domain.models.CartItem
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartRepositoryImpl(
    private val api: StoreApi,

): CartRepository {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    override val cartItems = _cartItems.asStateFlow()
    override suspend fun addToCart(product: Product) {
        _cartItems.update{ currentList ->
            val existing = currentList.find {it.product.id ==product.id }
            val newList = if(existing != null) {
                currentList.map{ item ->
                    if (item.product.id == product.id) item.copy(quantity = item.quantity)
                    else item
                }
            }else {
                currentList + CartItem(product, quantity = 1)
            }
            newList
        }
    }

    override suspend fun clearCart() {
        _cartItems.value = emptyList()
    }

    override suspend fun checkout(): Result<String> {
        return try {
            val items = _cartItems.value.map{
                CartProductDto(it.product.id, it.quantity)
            }

            val resp = api.checkout(CartRequestDto(products = items))
            Result.success("Order ${resp.id} placed successfully")

        }catch (e: Exception) {
            Result.failure(e)
        }
    }

}
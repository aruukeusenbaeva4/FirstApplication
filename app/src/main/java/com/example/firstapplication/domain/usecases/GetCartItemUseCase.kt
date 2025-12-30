package com.example.firstapplication.domain.usecases

import com.example.firstapplication.domain.models.CartItem
import com.example.firstapplication.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow

class GetCartItemUseCase(
    private val cartRepository: CartRepository
){
    operator fun invoke(): Flow<List<CartItem>> {
        return cartRepository.cartItems
    }
}
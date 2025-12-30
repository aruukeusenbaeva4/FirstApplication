package com.example.firstapplication.domain.usecases

import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.repository.CartRepository

class AddToCartUseCase (
    private val cartRepository: CartRepository
){
    suspend operator fun invoke( product: Product){
        cartRepository.addToCart(product)
    }
}
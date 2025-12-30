package com.example.firstapplication.domain.usecases

import com.example.firstapplication.domain.repository.CartRepository

class ClearCartUseCase (
    private val cartRepository: CartRepository
){
    suspend operator fun invoke(){
        cartRepository.clearCart()
    }
}
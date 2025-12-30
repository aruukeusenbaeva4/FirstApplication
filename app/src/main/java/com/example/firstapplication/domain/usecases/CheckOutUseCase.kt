package com.example.firstapplication.domain.usecases
import com.example.firstapplication.domain.repository.CartRepository

class CheckOutUseCase (
    private val cartRepository: CartRepository
){
    suspend operator fun invoke(): Result<String> {
        return cartRepository.checkout()
    }
}
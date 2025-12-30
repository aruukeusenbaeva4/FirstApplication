package com.example.firstapplication.domain.usecases

import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.repository.ProductRepository

class GetProductsByIdUseCase (
    private val repository: ProductRepository
){
        suspend operator fun invoke(id: Int): Product {
            return repository.getProductsById(id)
    }
}


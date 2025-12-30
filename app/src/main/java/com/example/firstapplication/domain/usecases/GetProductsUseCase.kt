package com.example.firstapplication.domain.usecases

import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.repository.ProductRepository

class GetProductsUseCase (
    private val repository: ProductRepository
){
    suspend operator fun invoke(): List<Product>{
        return repository.getProducts()
    }
}



package com.example.firstapplication.domain.repository

import com.example.firstapplication.domain.models.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductsById(id: Int): Product


}
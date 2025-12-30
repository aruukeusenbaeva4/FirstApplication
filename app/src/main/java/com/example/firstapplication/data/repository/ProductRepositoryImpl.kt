package com.example.firstapplication.data.repository

import com.example.firstapplication.data.datasource.StoreApi
import com.example.firstapplication.data.mappers.toDomain
import com.example.firstapplication.domain.models.Product
import com.example.firstapplication.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: StoreApi

): ProductRepository {
    override suspend fun getProducts(): List<Product> {
        val data = api.getAllProducts()
        return data.map { it.toDomain()}
    }

    override suspend fun getProductsById(id: Int): Product {
        val data = api.getProductsById(id)
        return data.toDomain()
    }
}
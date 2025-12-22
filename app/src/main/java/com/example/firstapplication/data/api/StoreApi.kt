package com.example.firstapplication.data.api

import com.example.firstapplication.data.model.ProductDto
import retrofit2.http.GET
import retrofit2.http.Path

interface StoreApi {

    @GET("products")
    suspend fun getAllProducts():List<ProductDto>

    @GET("products/{id}")
    suspend fun getProductsById(@Path("id") id: Int): ProductDto
}


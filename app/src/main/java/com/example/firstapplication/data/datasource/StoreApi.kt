package com.example.firstapplication.data.datasource

import com.example.firstapplication.data.models.CartRequestDto
import com.example.firstapplication.data.models.CartResponseDto
import com.example.firstapplication.data.models.ProductDto
import retrofit2.http.Body

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface StoreApi {
    @GET("products")
    suspend fun getAllProducts(): List<ProductDto>

    @GET("products/{id}")
    suspend fun getProductsById(@Path("id") id: Int): ProductDto


    @POST("carts")
    suspend fun checkout(@Body cart: CartRequestDto): CartResponseDto

}
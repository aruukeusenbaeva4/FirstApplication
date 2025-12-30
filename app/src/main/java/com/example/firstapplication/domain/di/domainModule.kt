package com.example.firstapplication.domain.di

import com.example.firstapplication.domain.usecases.AddToCartUseCase
import com.example.firstapplication.domain.usecases.CheckOutUseCase
import com.example.firstapplication.domain.usecases.ClearCartUseCase
import com.example.firstapplication.domain.usecases.GetCartItemUseCase
import com.example.firstapplication.domain.usecases.GetProductsByIdUseCase
import com.example.firstapplication.domain.usecases.GetProductsUseCase
import org.koin.dsl.module

val domainModule = module{
    factory{ GetProductsUseCase(repository = get()) }
    factory { GetProductsByIdUseCase(repository = get()) }

    factory { AddToCartUseCase(cartRepository = get()) }
    factory { CheckOutUseCase(cartRepository = get()) }
    factory { ClearCartUseCase(cartRepository = get()) }
    factory { GetCartItemUseCase(cartRepository = get()) }
}
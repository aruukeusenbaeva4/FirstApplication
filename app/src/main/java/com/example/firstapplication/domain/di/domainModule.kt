package com.example.firstapplication.domain.di

import com.example.firstapplication.domain.usecases.GetProductsByIdUseCase
import com.example.firstapplication.domain.usecases.GetProductsUseCase
import org.koin.dsl.module

val domainModule = module{
    factory{ GetProductsUseCase(repository = get()) }
    factory { GetProductsByIdUseCase(repository = get()) }
}
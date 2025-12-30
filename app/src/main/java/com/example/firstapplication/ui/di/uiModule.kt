package com.example.firstapplication.ui.di

import com.example.firstapplication.ui.fragments.cart.CartViewModel
import com.example.firstapplication.ui.fragments.product.ListViewModel
import com.example.firstapplication.ui.fragments.product.ProductDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module{
    viewModel { ListViewModel(get(), get()) }
    viewModel { ListViewModel(
        getProductsUseCase = get(),
        addToCartUseCase = get()
    ) }
    viewModel { ProductDetailViewModel(get()) }
    viewModel { CartViewModel(getCartItemUseCase = get(),
        addToCartUseCase = get(),
        checkOutUseCase = get(),
        clearCartUseCase = get())
    }

}
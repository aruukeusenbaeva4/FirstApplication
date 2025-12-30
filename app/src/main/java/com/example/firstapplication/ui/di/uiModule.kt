package com.example.firstapplication.ui.di

import com.example.firstapplication.ui.fragments.product.ListViewModel
import com.example.firstapplication.ui.fragments.product.ProductDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module{
    viewModel { ListViewModel(get(), get()) }
    viewModel { ProductDetailViewModel(get()) }
}
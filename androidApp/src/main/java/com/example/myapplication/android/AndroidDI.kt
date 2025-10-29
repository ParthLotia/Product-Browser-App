package com.example.myapplication.android

import com.example.myapplication.android.presentation.ProductListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val androidModule = module {
    viewModel { ProductListViewModel(get(), get()) }
}
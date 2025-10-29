package com.example.myapplication.domain.usecase

import com.example.myapplication.data.repository.ProductRepository

class SearchProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(query: String) = repository.searchProducts(query)
}
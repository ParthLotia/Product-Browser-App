package com.example.myapplication.domain.usecase

import com.example.myapplication.data.repository.ProductRepository

class GetProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(skip: Int) = repository.getProducts(skip)
}
package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.ProductApi
import com.example.myapplication.domain.model.ProductResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.myapplication.ui.Result

class ProductRepository(private val api: ProductApi) {
    suspend fun getProducts(skip: Int): Result<ProductResponse> = withContext(Dispatchers.Default) {
        try {
            Result.Success(api.getProducts(skip))
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun searchProducts(query: String): Result<ProductResponse> = withContext(Dispatchers.Default) {
        try {
            Result.Success(api.searchProducts(query))
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}

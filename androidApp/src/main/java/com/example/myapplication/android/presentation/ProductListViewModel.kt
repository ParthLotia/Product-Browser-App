package com.example.myapplication.android.presentation

import com.example.myapplication.domain.model.Product
import com.example.myapplication.domain.model.ProductResponse
import com.example.myapplication.domain.usecase.GetProductsUseCase
import com.example.myapplication.domain.usecase.SearchProductsUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.myapplication.ui.Result
import androidx.lifecycle.ViewModel

class ProductListViewModel(private val getProductsUseCase: GetProductsUseCase, private val searchProductsUseCase: SearchProductsUseCase)
    : ViewModel() {
    private val scope = CoroutineScope(Dispatchers.Main)
    private val _products = MutableStateFlow<Result<List<Product>>>(Result.Loading)
    val products: StateFlow<Result<List<Product>>> = _products

    private var skip = 0
    private val pageSize = 20
    private val accumulated = mutableListOf<Product>()

    fun loadProducts() {
        scope.launch {

            when (val res = getProductsUseCase(skip)) {
                is Result.Success<ProductResponse> -> {
                    val list = res.data.products
                    accumulated.addAll(list)
                    _products.value = Result.Success(accumulated.toList())
                }
                is Result.Error->{
                    _products.value = Result.Error(res.exception)
                }

                else -> {}
            }
        }
        skip += pageSize
    }

    fun loadMore() = loadProducts()

    fun search(query: String) {
        scope.launch {
            when (val res = searchProductsUseCase(query)) {
                is Result.Success<ProductResponse> -> {
                    _products.value = Result.Success(res.data.products)
                }
                is Result.Error -> _products.value = Result.Error(res.exception)
                else -> {}
            }
        }
    }
}

package com.example.myapplication.di

import com.example.myapplication.data.remote.ProductApi
import com.example.myapplication.data.repository.ProductRepository
import com.example.myapplication.domain.usecase.GetProductsUseCase
import com.example.myapplication.domain.usecase.SearchProductsUseCase
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import org.koin.core.context.startKoin
import org.koin.dsl.module

val sharedModule = module {
    single {
        HttpClient() {
            install(ContentNegotiation) {
                json()
            }
        }
    }
    single { ProductApi() }
    single { ProductRepository(get()) }
    single { GetProductsUseCase(get()) }

    factory { SearchProductsUseCase(get()) }


}

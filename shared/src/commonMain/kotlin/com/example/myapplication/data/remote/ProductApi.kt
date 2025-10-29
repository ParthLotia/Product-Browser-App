package com.example.myapplication.data.remote

import com.example.myapplication.domain.model.ProductResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ProductApi {

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.ALL  // can be HEADERS, BODY, INFO, etc.
        }
    }

    private val baseUrl = "https://dummyjson.com/products"

    suspend fun getProducts(skip: Int = 0, limit: Int = 20): ProductResponse {
        return client.get("$baseUrl?limit=$limit&skip=$skip").body()
    }

    suspend fun searchProducts(query: String, limit: Int = 30): ProductResponse {
        return client.get("$baseUrl/search?q=$query&limit=$limit").body()
    }
}
package com.example.myapplication.android.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.Result
import coil.compose.AsyncImage
import com.example.myapplication.android.presentation.ProductListViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductDetailScreen(productId: Int) {
    val viewModel: ProductListViewModel = koinViewModel()
    val uiState by viewModel.products.collectAsState()

    val product = (uiState as? Result.Success)?.data?.find { it.id == productId }

    product?.let { p ->
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            AsyncImage(model = p.thumbnail, contentDescription = null, modifier = Modifier.fillMaxWidth().height(220.dp))
            Spacer(Modifier.height(12.dp))
            Text(p.title, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Text("Brand: ${'$'} ${p.brand}")
            Text("Price: ${'$'} ${p.price}")
            Text("Rating: ${'$'} ${p.rating}")
            Spacer(Modifier.height(12.dp))
            p.description?.let { Text(it) }
        }
    } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Product not found")
    }
}

package com.example.myapplication.android.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.android.presentation.ProductListViewModel
import org.koin.androidx.compose.getViewModel
import com.example.myapplication.ui.Result
import org.koin.androidx.compose.koinViewModel

@ExperimentalMaterial3Api
@Composable
fun ProductListScreen(onProductClick: (Int) -> Unit) {
    val viewModel: ProductListViewModel = koinViewModel()
    val uiState by viewModel.products.collectAsState()

    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { viewModel.loadProducts() }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.weight(1f), placeholder = { Text("Search") })
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { viewModel.search(query) }) { Text("Search") }
        }
        Spacer(Modifier.height(8.dp))

        when (uiState) {
            is Result.Loading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            is Result.Error -> Text("Error: \${(uiState Error).exception.message}")
            is Result.Success -> {
                val list = (uiState as Result.Success).data
                LazyColumn {
                    items(list) { p ->
                        Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { onProductClick(p.id) }) {
                            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(model = p.thumbnail, contentDescription = null, modifier = Modifier.size(80.dp))
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(p.title, style = MaterialTheme.typography.headlineMedium)
                                    Text("${'$'} ${p.price}", style = MaterialTheme.typography.bodyMedium)
                                }
                            }

                        }
                    }
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.loadMore() }, modifier = Modifier.fillMaxWidth().padding(16.dp))
                        {
                            Text("Load more")
                        }
                    }
                }
            }
        }
    }
}

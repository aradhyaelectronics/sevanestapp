package `in`.sevanest.sevanestapp.ui.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.ui.search.viewmodel.SearchViewModel
import `in`.sevanest.sevanestapp.ui.search.viewmodel.SearchViewModelFactory
import `in`.sevanest.sevanestapp.ui.search.viewmodel.SearchUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchResultsScreen(query: String) {
    val context = LocalContext.current
    val searchViewModel: SearchViewModel = viewModel(factory = SearchViewModelFactory(context))
    val searchState by searchViewModel.searchState.collectAsState()

    LaunchedEffect(query) {
        searchViewModel.search(query, "default_city") // TODO: Replace with user's actual city
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Search Results for \"$query\"") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (val state = searchState) {
                is SearchUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is SearchUIState.Success -> {
                    if (state.products.isEmpty() && state.services.isEmpty()) {
                        Text("No results found.")
                    } else {
                        LazyColumn {
                            items(state.products) { product ->
                                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = product.name, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
                                        Text(text = "(Product)")
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(text = product.description)
                                    }
                                }
                            }
                            items(state.services) { service ->
                                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = service.name, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
                                        Text(text = "(Service)")
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(text = service.description)
                                    }
                                }
                            }
                        }
                    }
                }
                is SearchUIState.Error -> {
                    Text(text = state.message)
                }
                is SearchUIState.Idle -> { /* Do nothing */ }
            }
        }
    }
}
package `in`.sevanest.sevanestapp.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import `in`.sevanest.sevanestapp.SevanestApplication
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletViewModel
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletViewModelFactory
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletUIState
import `in`.sevanest.sevanestapp.util.ads.BannerAd

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController
) {
    val context = LocalContext.current
    val appContainer = (context.applicationContext as SevanestApplication).container
    val walletViewModel: WalletViewModel = viewModel(factory = WalletViewModelFactory(context))
    val walletState by walletViewModel.walletState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    // ... (serviceCategories and bottomNavItems remain the same)

    Scaffold(
        topBar = { /* ... */ },
        bottomBar = { /* ... */ }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search products & services") },
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = {
                    if (searchQuery.isNotBlank()) {
                        navController.navigate(Screen.SearchResults.createRoute(searchQuery))
                    }
                })
            )

            // ... (rest of the HomeScreen remains the same)
        }
    }
}
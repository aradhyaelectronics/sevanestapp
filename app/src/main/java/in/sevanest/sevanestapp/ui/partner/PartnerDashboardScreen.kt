package `in`.sevanest.sevanestapp.ui.partner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import `in`.sevanest.sevanestapp.SevanestApplication
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerStatsUIState
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModel
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModelFactory

data class DashboardAction(val name: String, val icon: ImageVector, val route: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartnerDashboardScreen(navController: NavController) {
    val context = LocalContext.current
    val appContainer = (context.applicationContext as SevanestApplication).container
    val partnerViewModel: PartnerViewModel = viewModel(factory = PartnerViewModelFactory(context))
    val partnerStatsState by partnerViewModel.partnerStatsState.collectAsState()
    
    // ... (actions and bottomNavItems remain the same)

    Scaffold(
        topBar = { /* ... */ },
        bottomBar = { /* ... */ }
    ) { innerPadding ->
        when (val state = partnerStatsState) {
            is PartnerStatsUIState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is PartnerStatsUIState.Success -> {
                val stats = state.stats
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp)
                ) {
                    if (stats.kycStatus != "Approved") {
                        // ... (KYC prompt card)
                    }

                    // Earnings Section
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(16.dp), /* ... */) {
                            Column {
                                Text("Total Revenue", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                                Text("₹${stats.totalRevenue.toBigDecimal().toPlainString()}", style = androidx.compose.material3.MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Wallet Balance
                    Card(modifier = Modifier.fillMaxWidth()) {
                         Row(modifier = Modifier.padding(16.dp), /* ... */) {
                            Column {
                                Text("Current Wallet Balance")
                                Text("₹${stats.walletBalance.toBigDecimal().toPlainString()}", style = androidx.compose.material3.MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                            }
                            Button(onClick = { navController.navigate(Screen.Withdrawal.route) }) {
                                Text("Withdraw")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Subscription Status
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(16.dp), /* ... */) {
                            Column {
                                Text("Subscription: ${stats.subscription?.plan ?: "None"}", fontWeight = FontWeight.Bold)
                                Text("Expires: ${stats.subscription?.expiresAt ?: "N/A"}")
                            }
                            Button(onClick = { navController.navigate(Screen.Subscription.route) }) {
                                Text(if (stats.subscription != null) "Renew" else "Subscribe")
                            }
                        }
                    }

                    // ... (Actions Grid)
                }
            }
            is PartnerStatsUIState.Error -> {
                Text(text = state.message)
            }
        }
    }
}

// ... (BottomNavItem data class)
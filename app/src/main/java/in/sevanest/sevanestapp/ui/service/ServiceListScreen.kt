package `in`.sevanest.sevanestapp.ui.service

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.service.viewmodel.ServiceViewModel
import `in`.sevanest.sevanestapp.ui.service.viewmodel.ServiceViewModelFactory
import `in`.sevanest.sevanestapp.ui.service.viewmodel.ServiceUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceListScreen(
    navController: NavController
) {
    val context = LocalContext.current
    val serviceViewModel: ServiceViewModel = viewModel(factory = ServiceViewModelFactory(context))
    val serviceState by serviceViewModel.serviceState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Services") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (serviceState) {
                is ServiceUIState.Loading -> {
                    // TODO: Show loading indicator
                }
                is ServiceUIState.Success -> {
                    val services = (serviceState as ServiceUIState.Success).services.groupBy { it.category }
                    LazyColumn {
                        services.forEach { (category, services) ->
                            item {
                                Text(text = category, style = androidx.compose.material3.MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
                            }
                            items(services) { service ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 8.dp)
                                        .clickable { navController.navigate(Screen.BookingForm.createRoute(service.id)) }
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = service.name, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
                                        Text(text = service.description)
                                        Text(text = "₹${service.basePrice}")
                                    }
                                }
                            }
                        }
                    }
                }
                is ServiceUIState.Error -> {
                    val message = (serviceState as ServiceUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
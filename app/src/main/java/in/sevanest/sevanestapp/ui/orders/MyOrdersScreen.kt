package `in`.sevanest.sevanestapp.ui.orders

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.MyOrdersUIState
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.OrderViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreen(orderViewModel: OrderViewModel) {
    val myOrdersState by orderViewModel.myOrdersState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Product Orders") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (myOrdersState) {
                is MyOrdersUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is MyOrdersUIState.Success -> {
                    val orders = (myOrdersState as MyOrdersUIState.Success).orders
                    if (orders.isEmpty()) {
                        Text("You have not placed any orders yet.")
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(orders) { order ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = "Order ID: ${order.id}")
                                        Spacer(modifier = Modifier.height(8.dp))
                                        // Assuming productId can be resolved to a name
                                        Text(text = "Product: ${order.productId}") 
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(text = "Amount: ₹${order.amount}")
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(text = "Status: ${order.status}")
                                    }
                                }
                            }
                        }
                    }
                }
                is MyOrdersUIState.Error -> {
                    val message = (myOrdersState as MyOrdersUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
package `in`.sevanest.sevanestapp.ui.product

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.SevanestApplication
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.CreateOrderUIState
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.OrderViewModel
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.OrderViewModelFactory
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.PayWithWalletUIState
import `in`.sevanest.sevanestapp.ui.product.viewmodel.ProductViewModel
import `in`.sevanest.sevanestapp.ui.product.viewmodel.ProductViewModelFactory
import `in`.sevanest.sevanestapp.ui.product.viewmodel.ProductUIState
import `in`.sevanest.sevanestapp.util.payment.PaymentManager

@Composable
fun ProductListScreen(
    orderViewModel: OrderViewModel
) {
    val context = LocalContext.current
    val appContainer = (context.applicationContext as SevanestApplication).container
    val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(appContainer))
    val productState by productViewModel.productState.collectAsState()
    val createOrderState by orderViewModel.createOrderState.collectAsState()
    val payWithWalletState by orderViewModel.payWithWalletState.collectAsState()
    val paymentManager = PaymentManager()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (productState) {
            is ProductUIState.Loading -> {
                CircularProgressIndicator()
            }
            is ProductUIState.Success -> {
                val products = (productState as ProductUIState.Success).products
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(products) { product ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = product.name)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = product.description)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = "₹${product.price}")
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(onClick = { orderViewModel.payWithWallet(product.id) }) {
                                    Text("Buy Now")
                                }
                            }
                        }
                    }
                }
            }
            is ProductUIState.Error -> {
                val message = (productState as ProductUIState.Error).message
                Text(text = message)
            }
        }

        when (payWithWalletState) {
            is PayWithWalletUIState.Loading -> {
                CircularProgressIndicator()
            }
            is PayWithWalletUIState.Success -> {
                LaunchedEffect(Unit) {
                    Toast.makeText(context, "Payment Successful!", Toast.LENGTH_SHORT).show()
                    orderViewModel.resetPayWithWalletState() // Reset state
                }
            }
            is PayWithWalletUIState.Error -> {
                // If wallet payment fails, fall back to creating a Razorpay order
                val error = (payWithWalletState as PayWithWalletUIState.Error).message
                if (error.contains("Insufficient")) {
                    orderViewModel.createOrder((payWithWalletState as PayWithWalletUIState.Error).message) // A bit hacky, better to pass productId
                } else {
                    LaunchedEffect(error) {
                        Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
                    }
                }
                orderViewModel.resetPayWithWalletState()
            }
            else -> {}
        }

        when (createOrderState) {
            is CreateOrderUIState.Loading -> {
                CircularProgressIndicator()
            }
            is CreateOrderUIState.Success -> {
                val response = (createOrderState as CreateOrderUIState.Success).response
                LaunchedEffect(response) {
                    paymentManager.startPayment(
                        activity = context as Activity,
                        orderId = response.razorpayOrderId!!,
                        amount = response.amount!!,
                        email = "user@example.com", // TODO: Replace with actual user email
                        phone = "9876543210" // TODO: Replace with actual user phone
                    )
                }
            }
            is CreateOrderUIState.Error -> {
                // Handle error
            }
            else -> {}
        }
    }
}
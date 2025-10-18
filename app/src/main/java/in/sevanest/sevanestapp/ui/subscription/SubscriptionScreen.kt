package `in`.sevanest.sevanestapp.ui.subscription

import android.app.Activity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.data.repository.SubscriptionRepository
import `in`.sevanest.sevanestapp.ui.subscription.viewmodel.SubscriptionViewModel
import `in`.sevanest.sevanestapp.ui.subscription.viewmodel.SubscriptionViewModelFactory
import `in`.sevanest.sevanestapp.ui.subscription.viewmodel.SubscriptionUIState
import `in`.sevanest.sevanestapp.util.payment.PaymentManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionScreen(subscriptionViewModel: SubscriptionViewModel = viewModel(factory = SubscriptionViewModelFactory(SubscriptionRepository()))) {
    val subscriptionState by subscriptionViewModel.subscriptionState.collectAsState()
    val context = LocalContext.current
    val paymentManager = PaymentManager()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Choose a Subscription Plan") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (subscriptionState) {
                is SubscriptionUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is SubscriptionUIState.Success -> {
                    val plans = (subscriptionState as SubscriptionUIState.Success).plans
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        plans.forEach { plan ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = plan.name, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
                                        Text(text = "₹${plan.price}")
                                    }
                                    Button(onClick = {
                                        paymentManager.startPayment(
                                            activity = context as Activity,
                                            amount = plan.price,
                                            email = "partner@example.com", // TODO: Replace with actual partner email
                                            phone = "9876543210" // TODO: Replace with actual partner phone
                                        )
                                        subscriptionViewModel.purchaseSubscription(plan)
                                    }) {
                                        Text("Subscribe")
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
                is SubscriptionUIState.Error -> {
                    val message = (subscriptionState as SubscriptionUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
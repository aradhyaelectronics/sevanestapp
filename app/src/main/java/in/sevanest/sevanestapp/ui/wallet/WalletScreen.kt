package `in`.sevanest.sevanestapp.ui.wallet

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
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
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletViewModel
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletViewModelFactory
import `in`.sevanest.sevanestapp.ui.wallet.viewmodel.WalletUIState
import `in`.sevanest.sevanestapp.util.payment.PaymentManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen() {
    val context = LocalContext.current
    val walletViewModel: WalletViewModel = viewModel(factory = WalletViewModelFactory(context))
    val walletState by walletViewModel.walletState.collectAsState()
    val paymentManager = PaymentManager()
    val rechargeAmounts = listOf(100.0, 200.0, 500.0)

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Wallet") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (walletState) {
                is WalletUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is WalletUIState.Success -> {
                    val balance = (walletState as WalletUIState.Success).balance
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = "Current Balance", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                                Text(text = "₹$balance", style = androidx.compose.material3.MaterialTheme.typography.headlineLarge)
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Recharge", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                        rechargeAmounts.forEach { amount ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "₹$amount")
                                    Button(onClick = {
                                        paymentManager.startPayment(
                                            activity = context as Activity,
                                            amount = amount,
                                            email = "user@example.com", // TODO: Replace with actual user email
                                            phone = "9876543210" // TODO: Replace with actual user phone
                                        )
                                        walletViewModel.rechargeWallet(amount)
                                    }) {
                                        Text("Recharge")
                                    }
                                }
                            }
                        }
                    }
                }
                is WalletUIState.Error -> {
                    val message = (walletState as WalletUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
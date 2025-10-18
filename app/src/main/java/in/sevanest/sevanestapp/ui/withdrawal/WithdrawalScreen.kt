package `in`.sevanest.sevanestapp.ui.withdrawal

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import `in`.sevanest.sevanestapp.data.repository.PartnerRepository
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModel
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.PartnerViewModelFactory
import `in`.sevanest.sevanestapp.ui.partner.viewmodel.WithdrawalRequestUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithdrawalScreen(navController: NavController, partnerViewModel: PartnerViewModel = viewModel(factory = PartnerViewModelFactory(LocalContext.current))) {
    var amount by remember { mutableStateOf("") }
    val walletState by partnerViewModel.partnerProfileState.collectAsState()
    val withdrawalState by partnerViewModel.withdrawalRequestState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("Request Withdrawal") }) }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Display current balance here (from walletState)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount to Withdraw") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { partnerViewModel.requestWithdrawal(amount.toDouble()) },
                    enabled = amount.isNotEmpty() // Add more validation later
                ) {
                    Text("Request Withdrawal")
                }
            }

            when (withdrawalState) {
                is WithdrawalRequestUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is WithdrawalRequestUIState.Success -> {
                    LaunchedEffect(Unit) {
                        Toast.makeText(context, "Withdrawal request submitted!", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    }
                }
                is WithdrawalRequestUIState.Error -> {
                    val message = (withdrawalState as WithdrawalRequestUIState.Error).message
                    LaunchedEffect(message) {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
                else -> {}
            }
        }
    }
}

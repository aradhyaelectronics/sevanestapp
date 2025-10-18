package `in`.sevanest.sevanestapp.ui.referral

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.ui.referral.viewmodel.ReferralViewModel
import `in`.sevanest.sevanestapp.ui.referral.viewmodel.ReferralViewModelFactory
import `in`.sevanest.sevanestapp.ui.referral.viewmodel.ReferralUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReferralScreen() {
    val context = LocalContext.current
    val referralViewModel: ReferralViewModel = viewModel(factory = ReferralViewModelFactory(context))
    val referralState by referralViewModel.referralState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Refer & Earn") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (referralState) {
                is ReferralUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is ReferralUIState.Success -> {
                    val referralCode = (referralState as ReferralUIState.Success).referralCode
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Share this code with your friends and earn rewards!", fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = referralCode,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = {
                            val sendIntent: Intent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, "Join Sevanest with my referral code: $referralCode")
                                type = "text/plain"
                            }
                            val shareIntent = Intent.createChooser(sendIntent, null)
                            context.startActivity(shareIntent)
                        }) {
                            Text("Share")
                        }
                    }
                }
                is ReferralUIState.Error -> {
                    val message = (referralState as ReferralUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
package `in`.sevanest.sevanestapp.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import `in`.sevanest.sevanestapp.ui.auth.viewmodel.AuthViewModel
import `in`.sevanest.sevanestapp.ui.auth.viewmodel.LogoutUIState
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.profile.viewmodel.UserProfileUIState
import `in`.sevanest.sevanestapp.ui.profile.viewmodel.UserViewModel
import `in`.sevanest.sevanestapp.ui.profile.viewmodel.UserViewModelFactory

@Composable
fun ProfileScreen(
    navController: NavController, 
    authViewModel: AuthViewModel
) {
    val context = LocalContext.current
    val userViewModel: UserViewModel = viewModel(factory = UserViewModelFactory(context))
    val logoutState by authViewModel.logoutState.collectAsState()
    val userProfileState by userViewModel.userProfileState.collectAsState()

    Scaffold {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp)
        ) {
            when (userProfileState) {
                is UserProfileUIState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is UserProfileUIState.Success -> {
                    val user = (userProfileState as UserProfileUIState.Success).user
                    // Profile Header
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile",
                            modifier = Modifier.size(64.dp)
                        )
                        Column(modifier = Modifier.padding(start = 16.dp)) {
                            Text(user.name, style = MaterialTheme.typography.headlineSmall)
                            Text(user.email, style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Wallet Section
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Wallet Balance", style = MaterialTheme.typography.bodyMedium)
                                Text("₹${user.walletBalance}", style = MaterialTheme.typography.headlineMedium)
                            }
                            Button(onClick = { navController.navigate(Screen.Wallet.route) }) {
                                Text("Recharge")
                            }
                        }
                    }
                }
                is UserProfileUIState.Error -> {
                    Text(text = (userProfileState as UserProfileUIState.Error).message)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Menu Options
            Column {
                ProfileMenuItem("My Service Bookings") { navController.navigate(Screen.Bookings.route) }
                ProfileMenuItem("My Product Orders") { navController.navigate(Screen.MyOrders.route) }
                ProfileMenuItem("Refer & Earn") { navController.navigate(Screen.Referral.route) }
                ProfileMenuItem("About Us") { navController.navigate(Screen.AboutUs.route) }
                ProfileMenuItem("Terms & Conditions") { navController.navigate(Screen.TermsAndConditions.route) }
                ProfileMenuItem("Privacy Policy") { navController.navigate(Screen.PrivacyPolicy.route) }
                ProfileMenuItem("Support") { navController.navigate(Screen.Support.route) }
                ProfileMenuItem("Logout") { authViewModel.logout() }
            }
        }
    }

    if (logoutState is LogoutUIState.Success) {
        LaunchedEffect(Unit) {
            navController.navigate(Screen.Login.route) {
                popUpTo(navController.graph.startDestinationId) { inclusive = true }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text, fontWeight = FontWeight.Bold)
        IconButton(onClick = onClick) {
            Icon(Icons.Default.ArrowForward, contentDescription = null)
        }
    }
}
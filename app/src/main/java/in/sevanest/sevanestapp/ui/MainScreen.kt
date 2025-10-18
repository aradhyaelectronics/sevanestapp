package `in`.sevanest.sevanestapp.ui

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import `in`.sevanest.sevanestapp.SevanestApplication
import `in`.sevanest.sevanestapp.data.local.SessionManager
import `in`.sevanest.sevanestapp.ui.auth.ForgotPasswordScreen
import `in`.sevanest.sevanestapp.ui.auth.LoginScreen
import `in`.sevanest.sevanestapp.ui.auth.SignUpScreen
import `in`.sevanest.sevanestapp.ui.auth.viewmodel.AuthViewModel
import `in`.sevanest.sevanestapp.ui.auth.viewmodel.AuthViewModelFactory
import `in`.sevanest.sevanestapp.ui.booking.AvailableJobsScreen
import `in`.sevanest.sevanestapp.ui.booking.BookingFormScreen
import `in`.sevanest.sevanestapp.ui.booking.MyAcceptedJobsScreen
import `in`.sevanest.sevanestapp.ui.booking.MyBookingsScreen
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModel
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModelFactory
import `in`.sevanest.sevanestapp.ui.home.HomeScreen
import `in`.sevanest.sevanestapp.ui.kyc.KycScreen
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.ui.orders.MyOrdersScreen
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.OrderViewModel
import `in`.sevanest.sevanestapp.ui.orders.viewmodel.OrderViewModelFactory
import `in`.sevanest.sevanestapp.ui.partner.PartnerDashboardScreen
import `in`.sevanest.sevanestapp.ui.product.AddProductScreen
import `in`.sevanest.sevanestapp.ui.product.ProductListScreen
import `in`.sevanest.sevanestapp.ui.profile.ProfileScreen
import `in`.sevanest.sevanestapp.ui.referral.ReferralScreen
import `in`.sevanest.sevanestapp.ui.search.SearchResultsScreen
import `in`.sevanest.sevanestapp.ui.service.ServiceListScreen
import `in`.sevanest.sevanestapp.ui.static.StaticContentScreen
import `in`.sevanest.sevanestapp.ui.subscription.SubscriptionScreen
import `in`.sevanest.sevanestapp.ui.support.SupportScreen
import `in`.sevanest.sevanestapp.ui.wallet.WalletScreen
import `in`.sevanest.sevanestapp.ui.withdrawal.WithdrawalScreen

@Composable
fun MainScreen() {
    val context = LocalContext.current
    val appContainer = (context.applicationContext as SevanestApplication).container
    val sessionManager = SessionManager(context)
    val authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory(appContainer, context))
    val bookingViewModel: BookingViewModel = viewModel(factory = BookingViewModelFactory(appContainer))
    val orderViewModel: OrderViewModel = viewModel(factory = OrderViewModelFactory(appContainer))
    val navController = rememberNavController()
    val token by sessionManager.authToken.collectAsState(initial = null)
    val role by sessionManager.userRole.collectAsState(initial = null)

    val startDestination = when {
        token.isNullOrEmpty() -> Screen.Login.route
        role == "Service Partner" -> Screen.PartnerDashboard.route
        else -> Screen.Home.route
    }

    NavHost(navController = navController, startDestination = startDestination) {
        // ... (other routes)
        composable(
            route = Screen.SearchResults.route,
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) {
            SearchResultsScreen(query = it.arguments?.getString("query")!!)
        }
    }
}
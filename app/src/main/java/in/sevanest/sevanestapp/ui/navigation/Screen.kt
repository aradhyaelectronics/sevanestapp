package `in`.sevanest.sevanestapp.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object TermsAndConditions : Screen("terms")
    object ForgotPassword : Screen("forgot_password")
    object Home : Screen("home")
    object Bookings : Screen("bookings")
    object MyOrders : Screen("my_orders")
    object Profile : Screen("profile")
    object Wallet : Screen("wallet")
    object Referral : Screen("referral")
    object Support : Screen("support")
    object ProductList : Screen("product_list")
    object PartnerDashboard : Screen("partner_dashboard")
    object Subscription : Screen("subscription")
    object AboutUs : Screen("about")
    object PrivacyPolicy : Screen("policy")
    object AddProduct : Screen("add_product")
    object ServiceList : Screen("service_list")
    object BookingForm : Screen("booking_form/{serviceId}") {
        fun createRoute(serviceId: String) = "booking_form/$serviceId"
    }
    object AvailableJobs : Screen("available_jobs")
    object MyAcceptedJobs : Screen("my_accepted_jobs")
    object Kyc : Screen("kyc")
    object Withdrawal : Screen("withdrawal")
    object SearchResults : Screen("search_results/{query}") {
        fun createRoute(query: String) = "search_results/$query"
    }
}
package `in`.sevanest.sevanestapp.data.remote.model

data class PartnerStatsResponse(
    val walletBalance: Double,
    val totalRevenue: Double,
    val kycStatus: String,
    val subscription: Subscription?
)

data class Subscription(
    val plan: String?,
    val expiresAt: String?
)
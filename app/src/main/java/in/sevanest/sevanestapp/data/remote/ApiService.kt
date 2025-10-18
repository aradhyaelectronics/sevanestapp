package `in`.sevanest.sevanestapp.data.remote

import `in`.sevanest.sevanestapp.data.remote.model.Booking
import `in`.sevanest.sevanestapp.data.remote.model.CreateBookingResponse
import `in`.sevanest.sevanestapp.data.remote.model.CreateOrderRequest
import `in`.sevanest.sevanestapp.data.remote.model.CreateOrderResponse
import `in`.sevanest.sevanestapp.data.remote.model.FcmTokenRequest
import `in`.sevanest.sevanestapp.data.remote.model.LoginRequest
import `in`.sevanest.sevanestapp.data.remote.model.LoginResponse
import `in`.sevanest.sevanestapp.data.remote.model.Order
import `in`.sevanest.sevanestapp.data.remote.model.PartnerStatsResponse
import `in`.sevanest.sevanestapp.data.remote.model.PayWithWalletRequest
import `in`.sevanest.sevanestapp.data.remote.model.Product
import `in`.sevanest.sevanestapp.data.remote.model.ReferralCodeResponse
import `in`.sevanest.sevanestapp.data.remote.model.RechargeRequest
import `in`.sevanest.sevanestapp.data.remote.model.Service
import `in`.sevanest.sevanestapp.data.remote.model.ServicePartner
import `in`.sevanest.sevanestapp.data.remote.model.SignUpRequest
import `in`.sevanest.sevanestapp.data.remote.model.SignUpResponse
import `in`.sevanest.sevanestapp.data.remote.model.StaticContentResponse
import `in`.sevanest.sevanestapp.data.remote.model.SubscriptionPlan
import `in`.sevanest.sevanestapp.data.remote.model.User
import `in`.sevanest.sevanestapp.data.remote.model.WalletBalanceResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // ... (other endpoints)

    @GET("partner/stats")
    suspend fun getPartnerStats(): PartnerStatsResponse
}
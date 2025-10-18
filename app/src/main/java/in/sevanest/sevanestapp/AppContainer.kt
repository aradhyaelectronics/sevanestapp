package `in`.sevanest.sevanestapp

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.repository.AuthRepository
import `in`.sevanest.sevanestapp.data.repository.BookingRepository
import `in`.sevanest.sevanestapp.data.repository.OrderRepository
import `in`.sevanest.sevanestapp.data.repository.PartnerRepository
import `in`.sevanest.sevanestapp.data.repository.ProductRepository
import `in`.sevanest.sevanestapp.data.repository.ReferralRepository
import `in`.sevanest.sevanestapp.data.repository.ServiceRepository
import `in`.sevanest.sevanestapp.data.repository.StaticContentRepository
import `in`.sevanest.sevanestapp.data.repository.UserRepository
import `in`.sevanest.sevanestapp.data.repository.WalletRepository

interface AppContainer {
    val authRepository: AuthRepository
    val bookingRepository: BookingRepository
    val orderRepository: OrderRepository
    val partnerRepository: PartnerRepository
    val productRepository: ProductRepository
    val referralRepository: ReferralRepository
    val serviceRepository: ServiceRepository
    val staticContentRepository: StaticContentRepository
    val userRepository: UserRepository
    val walletRepository: WalletRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    private val retrofitClient by lazy {
        RetrofitClient(context)
    }

    override val authRepository: AuthRepository by lazy {
        AuthRepository(retrofitClient.instance)
    }

    override val bookingRepository: BookingRepository by lazy {
        BookingRepository(retrofitClient.instance)
    }

    override val orderRepository: OrderRepository by lazy {
        OrderRepository(retrofitClient.instance)
    }

    override val partnerRepository: PartnerRepository by lazy {
        PartnerRepository(context, retrofitClient.instance)
    }

    override val productRepository: ProductRepository by lazy {
        ProductRepository(context, retrofitClient.instance)
    }

    override val referralRepository: ReferralRepository by lazy {
        ReferralRepository(retrofitClient.instance)
    }

    override val serviceRepository: ServiceRepository by lazy {
        ServiceRepository(retrofitClient.instance)
    }

    override val staticContentRepository: StaticContentRepository by lazy {
        StaticContentRepository(retrofitClient.instance)
    }

    override val userRepository: UserRepository by lazy {
        UserRepository(retrofitClient.instance)
    }

    override val walletRepository: WalletRepository by lazy {
        WalletRepository(retrofitClient.instance)
    }
}
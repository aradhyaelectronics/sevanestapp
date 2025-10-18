package `in`.sevanest.sevanestapp.util.analytics

import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics

object AnalyticsHelper {

    private var firebaseAnalytics: FirebaseAnalytics? = null

    private fun getInstance(context: Context): FirebaseAnalytics {
        if (firebaseAnalytics == null) {
            firebaseAnalytics = FirebaseAnalytics.getInstance(context)
        }
        return firebaseAnalytics!!
    }

    fun logEvent(context: Context, eventName: String, params: Bundle = Bundle.EMPTY) {
        getInstance(context).logEvent(eventName, params)
    }

    // --- Specific Event Helpers ---

    fun logUserLogin(context: Context) {
        logEvent(context, "login_user")
    }

    fun logPartnerLogin(context: Context) {
        logEvent(context, "login_partner")
    }

    fun logUserSignUp(context: Context) {
        logEvent(context, "signup_user")
    }

    fun logPartnerSignUp(context: Context) {
        logEvent(context, "signup_partner")
    }

    fun logProductPurchase(context: Context, productId: String, price: Double) {
        val params = Bundle().apply {
            putString("product_id", productId)
            putDouble("price", price)
        }
        logEvent(context, "purchase_product", params)
    }

    fun logServiceBooked(context: Context, serviceId: String) {
        val params = Bundle().apply {
            putString("service_id", serviceId)
        }
        logEvent(context, "book_service", params)
    }
}
package `in`.sevanest.sevanestapp.util.payment

import android.app.Activity
import com.razorpay.Checkout
import org.json.JSONObject

class PaymentManager {
    fun startPayment(activity: Activity, orderId: String, amount: Double, email: String, phone: String) {
        val checkout = Checkout()
        checkout.setKeyID("YOUR_KEY_ID") // TODO: Replace with your actual key

        try {
            val options = JSONObject()
            options.put("name", "Sevanest")
            options.put("description", "Product Purchase")
            options.put("theme.color", "#3399cc")
            options.put("currency", "INR")
            options.put("amount", amount * 100) // Amount in paise
            options.put("order_id", orderId)

            val prefill = JSONObject()
            prefill.put("email", email)
            prefill.put("contact", phone)
            options.put("prefill", prefill)

            checkout.open(activity, options)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
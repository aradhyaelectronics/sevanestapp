package `in`.sevanest.sevanestapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.razorpay.Checkout
import com.razorpay.PaymentData
import com.razorpay.PaymentResultWithDataListener
import `in`.sevanest.sevanestapp.ui.MainScreen
import `in`.sevanest.sevanestapp.ui.theme.SevanestappTheme

class MainActivity : ComponentActivity(), PaymentResultWithDataListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Checkout.preload(applicationContext)
        enableEdgeToEdge()
        setContent {
            SevanestappTheme {
                MainScreen()
            }
        }
    }

    override fun onPaymentSuccess(razorpayPaymentId: String?, paymentData: PaymentData?) {
        Toast.makeText(this, "Payment Successful: $razorpayPaymentId", Toast.LENGTH_SHORT).show()
    }

    override fun onPaymentError(code: Int, description: String?, paymentData: PaymentData?) {
        Toast.makeText(this, "Payment Failed: $description", Toast.LENGTH_SHORT).show()
    }
}
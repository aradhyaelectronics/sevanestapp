package `in`.sevanest.sevanestapp.ui.booking

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import `in`.sevanest.sevanestapp.data.remote.model.Booking
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModel
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.CreateBookingUIState
import `in`.sevanest.sevanestapp.ui.navigation.Screen
import `in`.sevanest.sevanestapp.util.payment.PaymentManager
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingFormScreen(
    navController: NavController, 
    serviceId: String, 
    bookingViewModel: BookingViewModel,
) {
    var address by remember { mutableStateOf("") }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState()
    val createBookingState by bookingViewModel.createBookingState.collectAsState()
    val context = LocalContext.current
    val paymentManager = PaymentManager()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Book Service") }) }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = { Text("Address") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { showDatePicker = true }) {
                    Text("Select Date")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { showTimePicker = true }) {
                    Text("Select Time")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        val calendar = Calendar.getInstance()
                        calendar.timeInMillis = datePickerState.selectedDateMillis!!
                        calendar.set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                        calendar.set(Calendar.MINUTE, timePickerState.minute)
                        bookingViewModel.createBooking(Booking("", serviceId, address, calendar.time, "Pending"))
                    },
                    enabled = address.isNotEmpty() && datePickerState.selectedDateMillis != null
                ) {
                    Text("Confirm Booking")
                }
            }

            when (val state = createBookingState) {
                is CreateBookingUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is CreateBookingUIState.SuccessWallet -> {
                    LaunchedEffect(Unit) {
                        Toast.makeText(context, "Booking successful! Paid with wallet.", Toast.LENGTH_SHORT).show()
                        bookingViewModel.resetCreateBookingState()
                        navController.navigate(Screen.Bookings.route) { popUpTo(Screen.BookingForm.route) { inclusive = true } }
                    }
                }
                is CreateBookingUIState.RequiresRazorpay -> {
                    val response = state.response
                    LaunchedEffect(response) {
                        paymentManager.startPayment(
                            activity = context as Activity,
                            orderId = response.razorpayOrderId!!,
                            amount = response.amount!!,
                            email = "user@example.com",
                            phone = "9876543210"
                        )
                        bookingViewModel.resetCreateBookingState()
                    }
                }
                is CreateBookingUIState.Error -> {
                    val message = state.message
                    LaunchedEffect(message) {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        bookingViewModel.resetCreateBookingState()
                    }
                }
                else -> {}
            }
        }

        if (showDatePicker) { /* ... */ }
        if (showTimePicker) { /* ... */ }
    }
}
package `in`.sevanest.sevanestapp.ui.booking

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.data.repository.BookingRepository
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModel
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModelFactory
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.MyBookingsUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBookingsScreen(bookingViewModel: BookingViewModel = viewModel(factory = BookingViewModelFactory(BookingRepository()))) {
    val myBookingsState by bookingViewModel.myBookingsState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Bookings") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (myBookingsState) {
                is MyBookingsUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is MyBookingsUIState.Success -> {
                    val bookings = (myBookingsState as MyBookingsUIState.Success).bookings
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(bookings) { booking ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(text = "Booking ID: ${booking.id}")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = "Service: ${booking.serviceId}")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = "Address: ${booking.address}")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = "Scheduled At: ${booking.scheduledAt}")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = "Status: ${booking.status}")
                                }
                            }
                        }
                    }
                }
                is MyBookingsUIState.Error -> {
                    val message = (myBookingsState as MyBookingsUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}
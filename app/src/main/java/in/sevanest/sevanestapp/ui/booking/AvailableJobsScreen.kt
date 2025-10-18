package `in`.sevanest.sevanestapp.ui.booking

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.data.repository.BookingRepository
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.AcceptJobUIState
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.AvailableJobsUIState
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModel
import `in`.sevanest.sevanestapp.ui.booking.viewmodel.BookingViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvailableJobsScreen(bookingViewModel: BookingViewModel = viewModel(factory = BookingViewModelFactory(BookingRepository()))) {
    val availableJobsState by bookingViewModel.availableJobsState.collectAsState()
    val acceptJobState by bookingViewModel.acceptJobState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("Available Jobs") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (availableJobsState) {
                is AvailableJobsUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is AvailableJobsUIState.Success -> {
                    val bookings = (availableJobsState as AvailableJobsUIState.Success).bookings
                    if (bookings.isEmpty()) {
                        Text("No available jobs at the moment.")
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(bookings) { booking ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = "Service: ${booking.serviceId}") // Simplified for now
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(text = "Address: ${booking.address}")
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(text = "Scheduled: ${booking.scheduledAt}")
                                        Spacer(modifier = Modifier.height(16.dp))
                                        Button(onClick = { bookingViewModel.acceptJob(booking.id) }) {
                                            Text("Accept Job")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                is AvailableJobsUIState.Error -> {
                    val message = (availableJobsState as AvailableJobsUIState.Error).message
                    Text(text = message)
                }
            }

            when (acceptJobState) {
                is AcceptJobUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is AcceptJobUIState.Success -> {
                    LaunchedEffect(Unit) {
                        Toast.makeText(context, "Job Accepted!", Toast.LENGTH_SHORT).show()
                        bookingViewModel.fetchAvailableJobs() // Refresh list
                    }
                }
                is AcceptJobUIState.Error -> {
                    val message = (acceptJobState as AcceptJobUIState.Error).message
                    LaunchedEffect(message) {
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
                else -> {}
            }
        }
    }
}
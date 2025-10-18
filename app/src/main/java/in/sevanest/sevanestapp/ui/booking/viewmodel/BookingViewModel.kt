package `in`.sevanest.sevanestapp.ui.booking.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.Booking
import `in`.sevanest.sevanestapp.data.remote.model.CreateBookingResponse
import `in`.sevanest.sevanestapp.data.repository.BookingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class MyBookingsUIState {
    object Loading : MyBookingsUIState()
    data class Success(val bookings: List<Booking>) : MyBookingsUIState()
    data class Error(val message: String) : MyBookingsUIState()
}

sealed class CreateBookingUIState {
    object Idle : CreateBookingUIState()
    object Loading : CreateBookingUIState()
    data class SuccessWallet(val booking: Booking) : CreateBookingUIState()
    data class RequiresRazorpay(val response: CreateBookingResponse) : CreateBookingUIState()
    data class Error(val message: String) : CreateBookingUIState()
}

// ... (other sealed classes remain the same)

class BookingViewModel(private val bookingRepository: BookingRepository) : ViewModel() {

    private val _myBookingsState = MutableStateFlow<MyBookingsUIState>(MyBookingsUIState.Loading)
    val myBookingsState: StateFlow<MyBookingsUIState> = _myBookingsState

    private val _createBookingState = MutableStateFlow<CreateBookingUIState>(CreateBookingUIState.Idle)
    val createBookingState: StateFlow<CreateBookingUIState> = _createBookingState

    // ... (other state flows remain the same)

    init {
        fetchMyBookings()
    }

    fun createBooking(booking: Booking) {
        viewModelScope.launch {
            _createBookingState.value = CreateBookingUIState.Loading
            try {
                val response = bookingRepository.createBooking(booking)
                if (response.paidByWallet) {
                    _createBookingState.value = CreateBookingUIState.SuccessWallet(response.booking!!)
                } else {
                    _createBooking_state.value = CreateBookingUIState.RequiresRazorpay(response)
                }
            } catch (e: Exception) {
                _createBookingState.value = CreateBookingUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
    
    fun resetCreateBookingState() {
        _createBookingState.value = CreateBookingUIState.Idle
    }

    // ... (other functions remain the same)
}
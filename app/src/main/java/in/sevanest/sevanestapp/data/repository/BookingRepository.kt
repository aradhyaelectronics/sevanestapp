package `in`.sevanest.sevanestapp.data.repository

import `in`.sevanest.sevanestapp.data.remote.ApiService
import `in`.sevanest.sevanestapp.data.remote.model.Booking
import `in`.sevanest.sevanestapp.data.remote.model.CreateBookingResponse

class BookingRepository(private val apiService: ApiService) {

    suspend fun createBooking(booking: Booking): CreateBookingResponse {
        return apiService.createBooking(booking)
    }

    suspend fun getMyBookings(): List<Booking> {
        return apiService.getMyBookings()
    }

    suspend fun getAvailableJobs(): List<Booking> {
        return apiService.getAvailableJobs()
    }

    suspend fun acceptJob(bookingId: String): Booking {
        return apiService.acceptJob(bookingId)
    }

    suspend fun getPartnerJobs(): List<Booking> {
        return apiService.getPartnerJobs()
    }
}
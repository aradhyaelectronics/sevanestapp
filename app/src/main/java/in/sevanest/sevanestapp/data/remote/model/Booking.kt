package `in`.sevanest.sevanestapp.data.remote.model

import java.util.Date

data class Booking(val id: String, val serviceId: String, val address: String, val scheduledAt: Date, val status: String)
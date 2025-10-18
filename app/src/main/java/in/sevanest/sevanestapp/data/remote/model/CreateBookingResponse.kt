package `in`.sevanest.sevanestapp.data.remote.model

data class CreateBookingResponse(
    val paidByWallet: Boolean,
    val booking: Booking?,
    val razorpayOrderId: String?,
    val amount: Double?
)
package `in`.sevanest.sevanestapp.data.remote.model

data class CreateOrderResponse(val orderId: String, val razorpayOrderId: String, val amount: Double)
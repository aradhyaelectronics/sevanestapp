package `in`.sevanest.sevanestapp.data.remote.model

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val partnerId: String,
    val city: String
)
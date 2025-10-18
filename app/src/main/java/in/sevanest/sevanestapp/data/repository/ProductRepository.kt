package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import android.net.Uri
import `in`.sevanest.sevanestapp.data.remote.ApiService
import `in`.sevanest.sevanestapp.data.remote.model.Product
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ProductRepository(private val context: Context, private val apiService: ApiService) {

    suspend fun getProducts(city: String?): List<Product> {
        return apiService.getProducts(city)
    }

    suspend fun createProduct(name: String, description: String, price: Double, imageUri: String, city: String): Product {
        val file = File(Uri.parse(imageUri).path!!)
        val requestFile = file.toRequestBody("image/*".toMediaTypeOrNull())
        val imagePart = MultipartBody.Part.createFormData("image", file.name, requestFile)

        val namePart = name.toRequestBody("text/plain".toMediaTypeOrNull())
        val descriptionPart = description.toRequestBody("text/plain".toMediaTypeOrNull())
        val pricePart = price.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        val cityPart = city.toRequestBody("text/plain".toMediaTypeOrNull())

        return apiService.createProduct(namePart, descriptionPart, pricePart, imagePart, cityPart)
    }
}
package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import android.net.Uri
import `in`.sevanest.sevanestapp.data.remote.ApiService
import `in`.sevanest.sevanestapp.data.remote.model.FcmTokenRequest
import `in`.sevanest.sevanestapp.data.remote.model.PartnerStatsResponse
import `in`.sevanest.sevanestapp.data.remote.model.ServicePartner
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class PartnerRepository(private val context: Context, private val apiService: ApiService) {

    suspend fun getPartnerProfile(): ServicePartner {
        return apiService.getPartnerProfile()
    }

    suspend fun uploadKyc(documentType: String, imageUri: Uri): ServicePartner {
        val file = context.contentResolver.openInputStream(imageUri)?.readBytes()!!
        val requestFile = file.toRequestBody("image/*".toMediaTypeOrNull())
        val imagePart = MultipartBody.Part.createFormData("kycDocument", "kyc.jpg", requestFile)
        val documentTypePart = documentType.toRequestBody("text/plain".toMediaTypeOrNull())
        
        return apiService.uploadKyc(documentTypePart, imagePart)
    }

    suspend fun updateFcmToken(token: String) {
        apiService.updateFcmToken(FcmTokenRequest(token))
    }

    suspend fun getPartnerStats(): PartnerStatsResponse {
        return apiService.getPartnerStats()
    }
}
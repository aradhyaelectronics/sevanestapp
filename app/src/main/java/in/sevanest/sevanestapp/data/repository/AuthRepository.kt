package `in`.sevanest.sevanestapp.data.repository

import `in`.sevanest.sevanestapp.data.remote.ApiService
import `in`.sevanest.sevanestapp.data.remote.model.LoginRequest
import `in`.sevanest.sevanestapp.data.remote.model.LoginResponse
import `in`.sevanest.sevanestapp.data.remote.model.SignUpRequest
import `in`.sevanest.sevanestapp.data.remote.model.SignUpResponse

class AuthRepository(private val apiService: ApiService) {

    suspend fun login(email: String, pass: String, role: String): LoginResponse {
        return apiService.login(LoginRequest(email, pass, role))
    }

    suspend fun signUp(name: String, email: String, phone: String, pass: String, role: String, referralCode: String?): SignUpResponse {
        return apiService.signUp(SignUpRequest(name, email, phone, pass, role, referralCode))
    }
}
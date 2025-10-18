package `in`.sevanest.sevanestapp.data.remote

import `in`.sevanest.sevanestapp.data.local.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val sessionManager: SessionManager) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking {
            sessionManager.authToken.first()
        }
        val request = chain.request().newBuilder()
        if (token != null && token.isNotEmpty()) {
            request.addHeader("x-auth-token", token)
        }
        return chain.proceed(request.build())
    }
}
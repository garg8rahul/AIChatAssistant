package com.rahulgarg.aichatassistant.data.remote.interceptor

import com.rahulgarg.aichatassistant.utils.ApiKeyProvider
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
            .newBuilder()
            .addHeader(
                "Authorization",
                "Bearer ${ApiKeyProvider.API_KEY}"
            )
            .addHeader("HTTP-Referer", "https://github.com/rahulgarg")
            .addHeader("X-Title", "AI Chat Assistant")
            .build()
        return chain.proceed(request)
    }
}
package com.nero.sdk.newapp.data.network

import java.io.IOException
import okhttp3.Interceptor
import okhttp3.Response

class RetryInterceptor(
    private val maxRetries: Int = 2,
    private val baseDelayMs: Long = 300
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        var attempt = 0
        var lastException: IOException? = null
        while (attempt <= maxRetries) {
            try {
                val response = chain.proceed(chain.request())
                if (response.isSuccessful || response.code < 500) {
                    return response
                }
                response.close()
            } catch (exception: IOException) {
                lastException = exception
            }
            val backoffMs = baseDelayMs * (1L shl attempt)
            Thread.sleep(backoffMs)
            attempt += 1
        }
        throw lastException ?: IOException("Network call failed after retries")
    }
}

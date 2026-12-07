package com.example.mvvmdaggerbasemodel.network

import android.app.Application
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.utils.Constant
import com.example.mvvmdaggerbasemodel.utils.Utils
import okhttp3.Interceptor
import okhttp3.Response
import okio.IOException
import javax.inject.Inject

class CustomInceptor @Inject constructor(
    val application: Application
) : Interceptor {

    lateinit var response: Response

    override fun intercept(chain: Interceptor.Chain): Response {
        if (!Utils.isNetworkAvailable(application)) {
            throw IOException(application.getString(R.string.no_internet_connection))
        }

        val request = chain.request().newBuilder()
            .addHeader(Constant.HEADER_KEY_1, "HeaderKeyValue1")
            .addHeader(Constant.HEADER_KEY_2, "HeaderKeyValue2")
            .build()

        try {
            response = chain.proceed(request)

        } catch (e: Exception) {
            throw IOException(e.message)
        }
        return response
    }
}
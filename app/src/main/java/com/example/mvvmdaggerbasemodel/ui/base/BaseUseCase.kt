package com.example.mvvmdaggerbasemodel.ui.base

import android.text.TextUtils
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.ApiService
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.network.ResponseCode
import com.example.mvvmdaggerbasemodel.utils.sharedpref.SharedPreferencesHelper
import kotlinx.coroutines.flow.Flow
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

abstract class BaseUseCase<in Request, ResponseType> {

    @Inject
    lateinit var sharedPreferences: SharedPreferencesHelper

    abstract suspend fun execute(request: Request): Flow<Resource<ApiResp<ResponseType?>>>

    fun getErrorMessage(
        throwable: Throwable,
        apiService: ApiService? = null,
        apiName: String = "",
    ): String {
        return when (throwable) {
            is SocketTimeoutException -> "Socket timeout error. Please try again."
            is ConnectException -> "Unable to connect to server. Please check your connection."
            is UnknownHostException -> "Unknown host. Please check your internet connection."
            is IOException -> "I/O error occurred. Please try again."
            else -> throwable.localizedMessage ?: "An unexpected error occurred."
        }
    }

    fun <T> ApiResp<T>.getAPIValidation(): String {
        var errorMsg = ""
        val validationList = this.options?.validation
        if (responseCode == ResponseCode.ERROR_CODE && !validationList.isNullOrEmpty()) {
            for ((loopCounter, i) in validationList.withIndex()) {
                errorMsg = if (TextUtils.isEmpty(errorMsg)) {
                    StringBuilder().apply {
                        if (validationList.size != 1) {
                            append(loopCounter + 1)
                            append(". ")
                        }
                        append(i)
                    }.toString()
                } else {
                    StringBuilder(errorMsg).apply {
                        append("\n\n")
                        append(loopCounter + 1)
                        append(". ")
                        append(i)
                    }.toString()
                }
            }
        }
        return errorMsg
    }
}

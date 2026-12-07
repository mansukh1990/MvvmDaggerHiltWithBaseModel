package com.example.mvvmdaggerbasemodel.ui.base

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mvvmdaggerbasemodel.BaseApplication
import com.example.mvvmdaggerbasemodel.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout
import java.io.IOException

abstract class BaseViewModel : ViewModel() {

    private val defaultNumberOfRetries = 3
    private val defaultTimeout = 10000L // 10sec

    private val _networkState = MutableLiveData<Boolean>()

    val networkState: LiveData<Boolean>
        get() = _networkState


    fun checkNetworkAvailability(): Boolean {
        val connectivityManager = BaseApplication.applicationContext()
            .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val capabilities =
            connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)

        return capabilities != null && (
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
                )
    }


    protected suspend fun <T> retryWithTimeout(
        numberOfRetries: Int = defaultNumberOfRetries,
        timeout: Long = defaultTimeout,
        block: suspend () -> T
    ) = retry(numberOfRetries) {
        withTimeout(timeout) {
            block()
        }
    }

    protected suspend fun <T> retry(
        numberOfRetries: Int,
        delayBetweenRetries: Long = 100,
        block: suspend () -> T
    ): T {
        repeat(numberOfRetries) {
            try {
                delay(delayBetweenRetries)
                return@repeat
            } catch (ignored: Exception) {
                // Ignored Exception
            }
        }
        return block() // last attempt
    }

    fun getErrorMessage(throwable: Throwable): String {
        return throwable.localizedMessage?.takeIf { it.isNotEmpty() }
            ?: BaseApplication.applicationContext().getString(R.string.network_error)
    }

    suspend fun <T> retryIO(
        times: Int = Int.MAX_VALUE,
        initialDelay: Long = 100, // 0.1 second
        maxDelay: Long = 1000,    // 1 second
        factor: Double = 2.0,
        block: suspend () -> T
    ): T {
        var currentDelay = initialDelay
        repeat(times - 1) {
            try {
                return block()
            } catch (e: IOException) {
                // you can log an error here and/or make a more finer-grained
                // analysis of the cause to see if retry is needed
            }
            delay(currentDelay)
            currentDelay = (currentDelay * factor).toLong().coerceAtMost(maxDelay)
        }
        return block() // last attempt
    }
}

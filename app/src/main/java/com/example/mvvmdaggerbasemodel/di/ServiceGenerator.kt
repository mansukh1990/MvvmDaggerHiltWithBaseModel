package com.example.mvvmdaggerbasemodel.di

import com.example.mvvmdaggerbasemodel.BuildConfig
import com.example.mvvmdaggerbasemodel.network.ApiService
import com.example.mvvmdaggerbasemodel.utils.ApiConstants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.CertificatePinner
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ServiceGenerator @Inject constructor() {
    private val okHttpBuilder: OkHttpClient.Builder = OkHttpClient.Builder()
    private val client: OkHttpClient


    private val accept = "Accept"
    private val contentTypeValue = "application/json"
    private val content_type = "Content-Type"
    private val appType = "App-Type"
    private val android = "Android"
    private val timeoutConnect = 60
    private val timeoutRead = 60

    val certificatePinner = CertificatePinner.Builder()
        // .add("*.celcius.in", "sha256/" + BuildConfig.SSL_CERTFICATE_PIN)
        .build()

    private var headerInterceptor = Interceptor { chain ->

        val original = chain.request()
        val request = original.newBuilder()
            .header(accept, contentTypeValue)
            .header(content_type, contentTypeValue).header(appType, android)
            .method(original.method, original.body).build()

        try {
            chain.proceed(request)
        } catch (e: Exception) {
            throw e
        }

    }

    private val logger: HttpLoggingInterceptor
        get() {
            val loggingInterceptor = HttpLoggingInterceptor()
            if (BuildConfig.DEBUG) {
                loggingInterceptor.apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            }
            return loggingInterceptor
        }

    init {
        try {
//            okHttpBuilder.certificatePinner(certificatePinner)
            okHttpBuilder.addInterceptor(headerInterceptor)
            okHttpBuilder.addInterceptor(logger)
            okHttpBuilder.connectTimeout(timeoutConnect.toLong(), TimeUnit.SECONDS)
            okHttpBuilder.readTimeout(timeoutRead.toLong(), TimeUnit.SECONDS)
            client = okHttpBuilder.build()
        } catch (e: Exception) {
            throw e
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = client


    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        try {
            return Retrofit.Builder()
                .baseUrl(ApiConstants.BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(ScalarsConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create()).build()
        } catch (e: Exception) {
            throw e
        }
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}

package com.example.mvvmdaggerbasemodel

import android.app.Application
import android.content.Context
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: MyApplication
            private set

        fun applicationContext(): Context {
            return instance.applicationContext
        }
    }
}

typealias BaseApplication = MyApplication

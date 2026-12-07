package com.example.mvvmdaggerbasemodel.utils.sharedpref

import android.content.SharedPreferences
import com.google.gson.Gson
import javax.inject.Inject

class SharedPreferencesHelper @Inject constructor(
    private val encryptedSharedPreferences: SharedPreferences
) {
    private val gson = Gson()

    companion object {
        const val PREF_NAME = "MVVMDaggerBasePref"
        const val AUTH_TOKEN = "auth_token"
        const val USER_NAME = "user_name"
        const val IS_LOGGED_IN = "is_logged_in"
        const val DEVICE_TOKEN = "device_token"
    }

    fun <T> savePreference(key: String, value: T) {
        val editor = encryptedSharedPreferences.edit()
        when (value) {
            is Int -> editor.putInt(key, value)
            is String -> editor.putString(key, value)
            is Boolean -> editor.putBoolean(key, value)
            is Long -> editor.putLong(key, value)
            is Float -> editor.putFloat(key, value)
        }
        editor.apply()
    }

    @Suppress("UNCHECKED_CAST")
    fun <T> getPreference(key: String, defaultValue: T): T {
        return when (defaultValue) {
            is Int -> encryptedSharedPreferences.getInt(key, defaultValue) as T
            is String -> encryptedSharedPreferences.getString(key, defaultValue) as T
            is Boolean -> encryptedSharedPreferences.getBoolean(key, defaultValue) as T
            is Long -> encryptedSharedPreferences.getLong(key, defaultValue) as T
            is Float -> encryptedSharedPreferences.getFloat(key, defaultValue) as T
            else -> defaultValue
        }
    }

    fun getToken(): String {
        return encryptedSharedPreferences.getString(AUTH_TOKEN, "") ?: ""
    }

    fun setToken(value: String?) {
        encryptedSharedPreferences.edit().putString(AUTH_TOKEN, value).apply()
    }

    fun clear() {
        encryptedSharedPreferences.edit().clear().apply()
    }
}

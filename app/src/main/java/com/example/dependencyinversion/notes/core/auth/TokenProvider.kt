package com.example.dependencyinversion.notes.core.auth

import android.content.SharedPreferences
import androidx.core.content.edit

interface TokenProvider {
    fun getToken() : String?
    fun saveToken(token: String)
    fun clearToken()
}


class TokenProviderImpl(
    private val sharedPreferences: SharedPreferences
) : TokenProvider {
    override fun clearToken() {
        sharedPreferences.edit {
            remove("token")
        }
    }

    override fun getToken(): String? {
        return sharedPreferences.getString("token", null)
    }

    override fun saveToken(token: String) {
        sharedPreferences.edit {
            putString("token", token)
        }
    }
}
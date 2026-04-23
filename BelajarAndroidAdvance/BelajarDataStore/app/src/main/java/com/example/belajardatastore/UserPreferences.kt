package com.example.belajardatastore

import android.content.Context
import androidx.core.content.edit

internal class UserPreferences(context: Context) {
    companion object {
        private const val NAME = "name"
        private const val EMAIL = "email"
        private const val AGE = "age"
    }
    private val preferences = context.getSharedPreferences(NAME, Context.MODE_PRIVATE)
    fun setUser(value: UserModel) {
        preferences.edit {
            putString(NAME, value.name)
            putInt(AGE, value.age)
            putString(EMAIL, value.email)
        }
    }
    fun getUser(): UserModel {
        val model = UserModel()
        model.name = preferences.getString(NAME, "")
        model.age = preferences.getInt(AGE, 0)
        model.email = preferences.getString(EMAIL, "")
        return model
    }
}
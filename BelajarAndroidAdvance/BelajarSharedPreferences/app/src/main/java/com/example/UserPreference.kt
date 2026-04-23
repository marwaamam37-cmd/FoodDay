package com.example

import android.content.Context
import androidx.core.content.edit
import com.example.belajarsharedpreferences.UserModel

internal class UserPreference(context: Context) {
    companion object {
        private const val PREFS_NAME = "user_pref"
        private const val NAME = "name"
        private const val EMAIL = "email"
        private const val AGE = "age"
        private const val PHONE_NUMBER = "phone"
        private const val LOVE_ML = "isLove"
    }
    private val preference = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    fun setUser(value: UserModel) { //Fungsi utk menyimpan data ke SharedPreferences
        preference.edit {
            putString(NAME, value.name)
            putString(EMAIL, value.email)
            putInt(AGE, value.age)
            putString(PHONE_NUMBER, value.phoneNumber)
            putBoolean(LOVE_ML, value.isLoveML)
        }
    }

    fun getUser(): UserModel { //Fungsi utk mengambil data dari SharedPreferences
        val model = UserModel()
        model.name = preference.getString(NAME, null)
        model.email = preference.getString(EMAIL, null)
        model.age = preference.getInt(AGE, 0)
        model.phoneNumber = preference.getString(PHONE_NUMBER, null)
        model.isLoveML = preference.getBoolean(LOVE_ML, false)
        return model
    }
}
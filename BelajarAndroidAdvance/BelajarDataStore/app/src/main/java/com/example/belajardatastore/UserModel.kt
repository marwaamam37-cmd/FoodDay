package com.example.belajardatastore

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserModel(
    var name: String? = null,
    var age: Int = 0,
    var email: String? = null
): Parcelable

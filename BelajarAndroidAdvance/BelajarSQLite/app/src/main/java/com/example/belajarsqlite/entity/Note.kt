package com.example.belajarsqlite.entity

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

//@Paecelize utk mengirim objek dengan intent ke activity lain
@Parcelize
data class Note(
    var id: Int = 0,
    var title: String? = null,
    var description: String? = null,
    var date: String? = null
): Parcelable

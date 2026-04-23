package com.example.mahasantrisharedpreferences

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class MahasantriModel(
    var namaMahasantri: String? = null,
    var emailMahasantri: String? = null,
    var jurusanMahasantri: String? = null,
    var umurMahasantri: Int = 0,
    var kelasMahasantri: String? = null,
    var isHadir: Boolean = false
): Parcelable

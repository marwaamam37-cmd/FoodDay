package com.example.mahasantrisharedpreferences

import android.content.Context

internal class MahasantriPreference(context: Context) {
    companion object {
        private const val PREFS_NAME = "mahasantri_pref"
        private const val NAMA = "nama"
        private const val EMAIL = "email"
        private const val JURUSAN = "jurusan"
        private const val UMUR = "umur"
        private const val KELAS = "kelas"
        private const val IS_HADIR = "is_hadir"
    }

    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    fun setMahasantri(value: MahasantriModel) {
        val editor = preferences.edit()
        editor.putString(NAMA, value.namaMahasantri)
        editor.putString(EMAIL, value.emailMahasantri)
        editor.putString(JURUSAN, value.jurusanMahasantri)
        editor.putInt(UMUR, value.umurMahasantri)
        editor.putString(KELAS, value.kelasMahasantri)
        editor.putBoolean(IS_HADIR, value.isHadir)
        editor.apply()
    }
    fun getMahasantri(): MahasantriModel {
        val model = MahasantriModel()
        model.namaMahasantri = preferences.getString(NAMA, "")
        model.emailMahasantri = preferences.getString(EMAIL, "")
        model.jurusanMahasantri = preferences.getString(JURUSAN, "")
        model.umurMahasantri = preferences.getInt(UMUR, 0)
        model.kelasMahasantri = preferences.getString(KELAS, "")
        model.isHadir = preferences.getBoolean(IS_HADIR, false)
        return model
    }
}

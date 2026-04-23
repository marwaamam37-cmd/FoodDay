package com.example.belajarsettingreference

import android.content.SharedPreferences
import android.os.Bundle
import androidx.preference.CheckBoxPreference
import androidx.preference.EditTextPreference
import androidx.preference.PreferenceFragmentCompat

class MyPreferenceFragment : PreferenceFragmentCompat(), SharedPreferences.OnSharedPreferenceChangeListener {
    private val nameKey by lazy { getString(R.string.key_name) }
    private val emailKey by lazy { getString(R.string.key_email) }
    private val ageKey by lazy { getString(R.string.key_age)}
    private val phoneKey by lazy { getString(R.string.key_phone)}
    private val loveMLKey by lazy { getString(R.string.key_love_ml)}

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        addPreferencesFromResource(R.xml.preferences)

        updateAllSumaries()
    }
    // untuk mengupdate semua summary saat terjadi perubahan
    private fun updateAllSumaries() {
        val sh = preferenceManager.sharedPreferences ?: return

        syncPreferences(sh, nameKey)
        syncPreferences(sh, emailKey)
        syncPreferences(sh, ageKey)
        syncPreferences(sh, phoneKey)
        syncPreferences(sh, loveMLKey)
    }
    private fun syncPreferences(sh: SharedPreferences, key: String) {
        val pref = findPreference<androidx.preference.Preference>(key) ?: return

        when (pref) {
            is EditTextPreference -> {
                pref.summary = sh.getString(key, "Tidak Ada")
            }
            is CheckBoxPreference -> {
                pref.isChecked = sh.getBoolean(key, false)
            }
        }
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences, key: String?) {
        if (key != null) {
            syncPreferences(sharedPreferences, key)
        }
    }

    override fun onResume() {
        super.onResume()
        preferenceManager.sharedPreferences?.registerOnSharedPreferenceChangeListener(this)
    }

    override fun onPause() {
        super.onPause()
        preferenceManager.sharedPreferences?.unregisterOnSharedPreferenceChangeListener(this)
    }
}
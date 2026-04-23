package com.example.belajardatastore
import androidx.lifecycle.asLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
class MainViewModel(private val pref: SettingsPreferences) : ViewModel() {
    fun getThemeSettings(): LiveData<Boolean> {
        return pref.getThemeSetting().asLiveData()
    }
    fun saveThemeSetting(isDarkModeActive: Boolean) {
        viewModelScope.launch {
            pref.saveThemeSetting(isDarkModeActive)
        }
    }
    fun getMahasantri(): LiveData<String?> {
        return pref.getMahasantri().asLiveData()
    }
    fun saveMahasantri(name: String, age: Int, email: String) {
        viewModelScope.launch {
            pref.saveMahasantri(name, age, email)
        }
    }
}

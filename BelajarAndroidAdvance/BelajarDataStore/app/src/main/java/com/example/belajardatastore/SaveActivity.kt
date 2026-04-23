package com.example.belajardatastore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.belajardatastore.databinding.ActivitySaveBinding
class SaveActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySaveBinding
    private lateinit var userModel: UserModel
    private var isPreferenceEmpty = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySaveBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pref = SettingsPreferences.getInstance(application.dataStore)
        val mainViewModel = ViewModelProvider(this, ViewModelFactory(pref))[MainViewModel::class.java]

        mainViewModel.getMahasantri().observe(this) { data ->
            if (!data.isNullOrEmpty()) {
                isPreferenceEmpty = false
                val parts = data.split(" - ")
                if (parts.size == 3) {
                    userModel = UserModel(
                        name = parts[0],
                        age = parts[1].toIntOrNull() ?: 0,
                        email = parts[2]
                    )
                    populateView(userModel)
                }
            } else {
                showExistingPreference()
            }
        }
    }
    private fun showExistingPreference() {
        val mUserPreference = UserPreferences(this)
        userModel = mUserPreference.getUser()
        if (userModel.name.isNullOrEmpty()) {
            isPreferenceEmpty = true
            populateView(UserModel("Tidak Ada", 0, "Tidak Ada"))
        } else {
            isPreferenceEmpty = false
            populateView(userModel)
        }
    }
    private fun populateView(userModel: UserModel) {
        with(binding) {
            tvName.text = if (userModel.name.isNullOrEmpty()) "Tidak Ada" else userModel.name
            tvEmail.text = if (userModel.email.isNullOrEmpty()) "Tidak Ada" else userModel.email
            tvAge.text = if (userModel.age == 0) "0" else userModel.age.toString()
        }
    }
}

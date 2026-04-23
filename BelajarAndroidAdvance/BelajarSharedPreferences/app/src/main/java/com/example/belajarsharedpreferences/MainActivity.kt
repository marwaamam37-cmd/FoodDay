package com.example.belajarsharedpreferences

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.example.UserPreference
import com.example.belajarsharedpreferences.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityMainBinding
    private lateinit var userModel: UserModel
    private lateinit var mUserPreference: UserPreference
    private var isPreferenceEmpty = false
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == FormUserPreferenceActivity.RESULT_CODE) {
            val dataIntent = result.data

            if (dataIntent != null) {
                val receivedUser = dataIntent.getParcelableExtra(
                    FormUserPreferenceActivity.EXTRA_RESULT,
                    UserModel::class.java
                )
                receivedUser?.let {
                    userModel = it
                    populateView(it)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        mUserPreference = UserPreference(this)
        showExistingPreference()

        binding.btnChange.setOnClickListener(this)
    }
    private fun showExistingPreference() {
        userModel = mUserPreference.getUser()
        populateView(userModel)
    }
    private fun populateView(userModel: UserModel) {
        with(binding) {
            tvName.text = if (userModel.name.toString().isEmpty()) "Tidak Ada" else userModel.name
            tvEmail.text = if (userModel.email.toString().isEmpty()) "Tidak Ada" else userModel.email
            tvAge.text = userModel.age.toString().ifEmpty { "Tidak Ada" }
            tvPhone.text = if (userModel.phoneNumber.toString().isEmpty()) "Tidak Ada" else userModel.phoneNumber
            tvIsLoveMl.text = if (userModel.isLoveML) "Ya" else "Tidak"
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onClick(v: View?) {
        if (v?.id == R.id.btn_change) {
            val intent = Intent(this, FormUserPreferenceActivity::class.java).apply {
                if (!isPreferenceEmpty) {
                    putExtra(
                        FormUserPreferenceActivity.EXTRA_TYPE_FORM,
                        FormUserPreferenceActivity.TYPE_EDIT
                    )
                }
                putExtra("USER", userModel)
            }

            resultLauncher.launch(intent)
        }
    }
}

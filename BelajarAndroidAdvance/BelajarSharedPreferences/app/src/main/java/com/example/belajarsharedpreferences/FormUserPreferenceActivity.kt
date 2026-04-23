package com.example.belajarsharedpreferences

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import com.example.UserPreference
import com.example.belajarsharedpreferences.databinding.ActivityFormUserPreferenceBinding

class FormUserPreferenceActivity : AppCompatActivity(), View.OnClickListener {
    companion object {
        const val EXTRA_TYPE_FORM = "extra_type_form"
        const val EXTRA_RESULT = "extra_result"
        const val RESULT_CODE = 101
        const val TYPE_EDIT = 1
        const val FIELD_REQUIRED = "Field tidak boleh kosong"
        const val FIELD_DIGIT_ONLY = "Hanya boleh terisi numerik"
        const val FIELD_IS_NOT_VALID = "Email tidak valid"
    }
    private lateinit var userModel: UserModel
    private lateinit var binding: ActivityFormUserPreferenceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormUserPreferenceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        binding.btnSave.setOnClickListener(this)

        userModel = intent.getParcelableExtra("USER") ?: UserModel()

        if (intent.getIntExtra(EXTRA_TYPE_FORM, 0) == TYPE_EDIT) {
            showPreferenceInForm()
        }
    }
    private fun showPreferenceInForm() {
        with(binding) {
            etName.setText(userModel.name)
            etEmail.setText(userModel.email)
            etAge.setText(userModel.age.toString())
            etPhone.setText(userModel.phoneNumber)
            rbYes.isChecked = userModel.isLoveML
            rbNo.isChecked = !userModel.isLoveML
        }
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.btn_save) {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val isLoveML = binding.rgLoveMl.checkedRadioButtonId == R.id.rb_yes

            if (name.isEmpty()) {
                binding.etName.error = FIELD_REQUIRED
                return
            }

            if (email.isEmpty()) {
                binding.etEmail.error = FIELD_REQUIRED
                return
            }

            if (!isValidEmail(email)) {
                binding.etEmail.error = FIELD_IS_NOT_VALID
                return
            }

            if (age.isEmpty()) {
                binding.etAge.error = FIELD_REQUIRED
                return
            }

            if (!age.isDigitsOnly()) {
                binding.etAge.error = FIELD_DIGIT_ONLY
                return
            }

            if (phone.isEmpty()) {
                binding.etPhone.error = FIELD_REQUIRED
                return
            }

            if (!phone.isDigitsOnly()) {
                binding.etPhone.error = FIELD_DIGIT_ONLY
                return
            }

            saveUser(name, email, age, phone, isLoveML)

            val resultIntent = Intent()
            resultIntent.putExtra(EXTRA_RESULT, userModel)
            setResult(RESULT_CODE, resultIntent)
            finish()
        }
    }
    private fun saveUser(name: String, email: String, age: String, phone: String, isLoveML: Boolean) {
        val userPreference = UserPreference(this)
        userModel.name = name
        userModel.email = email
        userModel.age = Integer.parseInt(age)
        userModel.phoneNumber = phone
        userModel.isLoveML = isLoveML
        userPreference.setUser(userModel)
        Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show()
    }
    private fun isValidEmail(email: CharSequence): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
package com.example.mahasantrisharedpreferences

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import com.example.mahasantrisharedpreferences.databinding.ActivityFormMahasantriPreferenceBinding

class FormMahasantriPreferenceActivity : AppCompatActivity(), View.OnClickListener {
    companion object {
        const val EXTRA_TYPE_FORM = "extra_type_form"
        const val EXTRA_RESULT = "extra_result"
        const val RESULT_CODE = 101
        const val TYPE_EDIT = 1
        const val FIELD_REQUIRED = "Field tidak boleh kosong"
        const val FIELD_DIGIT_ONLY = "Hanya boleh terisi numerik"
        const val FIELD_IS_NOT_VALID = "Email tidak valid"
    }
    private lateinit var mahasantriModel: MahasantriModel
    private lateinit var binding: ActivityFormMahasantriPreferenceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormMahasantriPreferenceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener(this)

        mahasantriModel = intent.getParcelableExtra("MahasantriModel") ?: MahasantriModel()

        if (intent.getIntExtra(EXTRA_TYPE_FORM, 0) == TYPE_EDIT) {
            showPreferenceInForm()
        }
    }

    private fun showPreferenceInForm() {
        with(binding) {
            etName.setText(mahasantriModel.namaMahasantri)
            etEmail.setText(mahasantriModel.emailMahasantri)
            etJurusan.setText(mahasantriModel.jurusanMahasantri)
            etAge.setText(mahasantriModel.umurMahasantri.toString())
            etKelas.setText(mahasantriModel.kelasMahasantri)
            rbYes.isChecked = mahasantriModel.isHadir
            rbNo.isChecked = !mahasantriModel.isHadir
        }
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.btn_save) {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val jurusan = binding.etJurusan.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val kelas = binding.etKelas.text.toString().trim()
            val isHadir = binding.rgKehadiran.checkedRadioButtonId == R.id.rb_yes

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
            if (jurusan.isEmpty()) {
                binding.etJurusan.error = FIELD_REQUIRED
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
            if (kelas.isEmpty()) {
                binding.etKelas.error = FIELD_REQUIRED
                return
            }

            saveMahasantri(name, email, jurusan, age, kelas, isHadir)

            val resultIntent = Intent()
            resultIntent.putExtra(EXTRA_RESULT, mahasantriModel)
            setResult(RESULT_CODE, resultIntent)
            finish()
        }
    }

    private fun saveMahasantri(name: String, email: String, jurusan: String, age: String, kelas: String, isHadir: Boolean) {
        val mahasantriPreference = MahasantriPreference(this)
        mahasantriModel.namaMahasantri = name
        mahasantriModel.emailMahasantri = email
        mahasantriModel.jurusanMahasantri = jurusan
        mahasantriModel.umurMahasantri = age.toInt()
        mahasantriModel.kelasMahasantri = kelas
        mahasantriModel.isHadir = isHadir
        mahasantriPreference.setMahasantri(mahasantriModel)
        Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show()
    }
    private fun isValidEmail(email: CharSequence): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}

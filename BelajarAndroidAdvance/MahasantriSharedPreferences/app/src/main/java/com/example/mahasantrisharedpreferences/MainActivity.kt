package com.example.mahasantrisharedpreferences

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mahasantrisharedpreferences.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var mahasantriPreference: MahasantriPreference
    private lateinit var mahasantriModel: MahasantriModel

    private val resultLauncher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == FormMahasantriPreferenceActivity.RESULT_CODE && result.data != null) {
            showExistingPreference()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mahasantriPreference = MahasantriPreference(this)
        showExistingPreference()

        binding.btnChange.setOnClickListener(this)
    }
    private fun showExistingPreference() {
        mahasantriModel = mahasantriPreference.getMahasantri()
        populateView(mahasantriModel)
    }
    private fun populateView(mahasantriModel: MahasantriModel) {
        with(binding) {
            tvName.text = if (mahasantriModel.namaMahasantri.isNullOrEmpty()) "Tidak Ada" else mahasantriModel.namaMahasantri
            tvEmail.text = if (mahasantriModel.emailMahasantri.isNullOrEmpty()) "Tidak Ada" else mahasantriModel.emailMahasantri
            tvJurusan.text = if (mahasantriModel.jurusanMahasantri.isNullOrEmpty()) "Tidak Ada" else mahasantriModel.jurusanMahasantri
            tvAge.text = if (mahasantriModel.umurMahasantri == 0) "Tidak Ada" else mahasantriModel.umurMahasantri.toString()
            tvKelas.text = if (mahasantriModel.kelasMahasantri.isNullOrEmpty()) "Tidak Ada" else mahasantriModel.kelasMahasantri
            tvAbsensi.text = if (mahasantriModel.isHadir) "Hadir" else "Tidak Hadir"
        }
    }

    override fun onClick(v: View) {
        if (v.id == R.id.btn_change) {
            val intent = Intent(this@MainActivity, FormMahasantriPreferenceActivity::class.java)
            resultLauncher.launch(intent)
        }
    }
}

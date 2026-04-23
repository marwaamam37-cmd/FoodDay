package com.example.nyobanyoba

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.nyobanyoba.databinding.ActivityMainBinding

/**
 * Activity utama yang berfungsi sebagai menu navigasi dan juga
 * memiliki fitur perhitungan volume/hasil perkalian dasar.
 */
class MainActivity : AppCompatActivity() {
    // Inisialisasi View Binding untuk mengakses elemen UI tanpa findViewById
    private lateinit var binding: ActivityMainBinding
    
    // Inisialisasi ViewModel menggunakan delegasi 'viewModels()'
    // ViewModel digunakan untuk menyimpan dan mengelola data terkait UI
    private val viewModel: MainViewModel by viewModels()

    /**
     * Fungsi yang dipanggil saat Activity pertama kali dibuat.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Menyiapkan View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Listener untuk tombol 'Storage' guna berpindah ke halaman File Storage
        binding.btnStorage.setOnClickListener {
            val intent = Intent(this, FileStorageActivity::class.java)
            startActivity(intent)
        }

        // Listener untuk tombol 'Second' guna berpindah ke halaman Second Activity
        binding.btnSecond.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Listener untuk tombol 'Calculate' untuk melakukan perhitungan matematika
        binding.btnCalculate.setOnClickListener {
            // Mengambil input teks dari EditText dan menghapus spasi di awal/akhir (trim)
            val width = binding.etWidth.text.toString().trim()
            val height = binding.etHeigth.text.toString().trim()
            val length = binding.etLength.text.toString().trim()

            // Validasi input: Memastikan semua field telah diisi
            when {
                width.isEmpty() -> {
                    binding.etWidth.error = "Masih kosong"
                }
                height.isEmpty() -> {
                    binding.etHeigth.error = "Masih kosong"
                }
                length.isEmpty() -> {
                    binding.etLength.error = "Masih kosong"
                }
                else -> {
                    // Jika valid, lakukan perhitungan melalui ViewModel
                    viewModel.calculate(width.toInt(), height.toInt(), length.toInt())
                    // Tampilkan hasilnya ke layar
                    displayResult(viewModel.result)
                }
            }
        }
    }

    /**
     * Fungsi pembantu untuk menampilkan angka hasil perhitungan ke TextView.
     * @param result Hasil perhitungan dalam bentuk Integer.
     */
    private fun displayResult(result: Int) {
        binding.tvResult.text = result.toString()
    }
}

package com.example.belajarinternalstorage

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.belajarinternalstorage.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_del -> {
                    buatBaru()
                    true
                }
                R.id.action_open -> {
                    tampilkanDaftarBerkas()
                    true
                }
                else -> false
            }
        }

        binding.fabSave.setOnClickListener {
            simpanBerkas()
        }
    }
    private fun buatBaru(){
        binding.editTitle.text?.clear()
        binding.editFile.text?.clear()

        Toast.makeText(this, "Layar telah dibersihkan", Toast.LENGTH_SHORT).show()
    }

    private fun tampilkanDaftarBerkas() {
        val berkas = fileList()
            .filter { it != "profileInstalled" }
            .toTypedArray()

        if (berkas.isEmpty()) {
            Toast.makeText(this, "Tidak ada berkas yang tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        MaterialAlertDialogBuilder(this)
            .setTitle("P{ilih Catatan")
            .setItems(berkas) {_, which ->
                muatData(berkas[which])
            }
            .show()
    }
    private fun                                                                                                                                                                                                                                                                                                                                                                                                           muatData(judul: String) {
        val fileModel = FileHelper.readFromFile(this, judul)
        binding.editTitle.setText(fileModel.fileName)
        binding.editFile.setText(fileModel.data)

        Toast.makeText(this, "Membuka ${fileModel.fileName}", Toast.LENGTH_SHORT).show()
    }
    private fun simpanBerkas() {
        val judul = binding.editTitle.text.toString()
        val data = binding.editFile.text.toString()

        if (judul.isEmpty()) {
            Toast.makeText(this, "Judul tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val model = FileModel(judul, data)
        FileHelper.writeToFile(model, this)
        Toast.makeText(this, "Berhasil menyimpan ${model.fileName}", Toast.LENGTH_SHORT).show()
    }
}
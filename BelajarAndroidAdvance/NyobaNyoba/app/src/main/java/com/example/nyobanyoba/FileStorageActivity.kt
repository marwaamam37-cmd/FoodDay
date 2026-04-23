package com.example.nyobanyoba

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.nyobanyoba.databinding.ActivityFileStorageBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class FileStorageActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFileStorageBinding

    /**
     * Fungsi utama yang dipanggil saat Activity pertama kali dibuat.
     * Digunakan untuk inisialisasi UI, View Binding, dan event listener.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFileStorageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengatur listener untuk menu di toolbar (Hapus/Baru dan Buka File)
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_del -> {
                    buatBaru()
                    true
                }
                R.id.action_open -> {
                    bukaFile()
                    true
                }
                else -> false
                }
            }

        // Mengatur listener untuk tombol simpan (FloatingActionButton)
        binding.fabSave.setOnClickListener {
            simpanFile()
        }
    }

    /**
     * Membersihkan teks pada input judul dan isi file untuk membuat catatan baru.
     */
    private fun buatBaru(){
        binding.editTitle.text?.clear()
        binding.editFile.text?.clear()

        Toast.makeText(this, "Berhasil Menghapus", Toast.LENGTH_SHORT).show()
    }

    /**
     * Menampilkan dialog daftar file yang tersimpan di penyimpanan internal aplikasi.
     * Jika tidak ada file, akan muncul pesan Toast.
     */
    private fun bukaFile(){
        // Mengambil daftar file dan menyaring file sistem yang tidak diperlukan
        val berkas = fileList()
            .filter { it != "profileInstalled" }
            .toTypedArray()

        if (berkas.isEmpty()) {
            Toast.makeText(this, "Tidak ada berkas yang tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        // Menampilkan dialog pilihan file menggunakan MaterialAlertDialog
        MaterialAlertDialogBuilder(this)
            .setTitle("Pilih Catatan")
            .setItems(berkas) { _, which ->
                muatFile(berkas[which])
            }
            .show()
    }

    /**
     * Membaca isi dari file yang dipilih dan menampilkannya kembali ke layar (EditText).
     * @param fileName Nama file yang akan dibuka.
     */
    private fun muatFile(fileName: String) {
        val fileModel = FileHelper.readFromFile(this, fileName)
        binding.editTitle.setText(fileModel.fileName)
        binding.editFile.setText(fileModel.data)

        Toast.makeText(this, "Berhasil Membuka Berkas", Toast.LENGTH_SHORT).show()
    }

    /**
     * Mengambil input dari user (judul dan isi) lalu menyimpannya ke penyimpanan internal.
     * Menggunakan FileHelper untuk proses penulisan file.
     */
    private fun simpanFile() {
        val judul = binding.editTitle.text.toString()
        val data = binding.editFile.text.toString()

        // Validasi agar judul tidak kosong saat disimpan
        if(judul.isEmpty()) {
            Toast.makeText(this, "Judul Tidak Boleh Kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val model = FileModel(judul, data)
        FileHelper.writeToFile(model, this)
        Toast.makeText(this, "Berhasil Menyimpan", Toast.LENGTH_SHORT).show()
    }
}
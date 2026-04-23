package com.example.nyobanyoba

import androidx.lifecycle.ViewModel

/**
 * MainViewModel bertanggung jawab untuk mengelola data dan logika bisnis
 * untuk perhitungan matematika dasar dan geometri.
 */
class MainViewModel : ViewModel() {
    // Variabel untuk menyimpan hasil perhitungan terakhir
    var result = 0

    /**
     * Fungsi untuk melakukan operasi perkalian dan pembagian sekaligus.
     * Mengalikan width dan height, lalu membaginya dengan length.
     */
    fun calculate(width: Int, height: Int, length: Int) {
        result = width * height / length
    }

    /**
     * Fungsi untuk menghitung keliling persegi panjang.
     * Rumus: 2 * (panjang + lebar)
     */
    fun kelilingPersegiPanjang(panjang: Int, lebar: Int): Int {
        result = 2 * (panjang + lebar)
        return result
    }
}

/**
 * Data class untuk merepresentasikan model file sederhana.
 */
data class FileModel(
    val fileName: String,
    val data: String
)

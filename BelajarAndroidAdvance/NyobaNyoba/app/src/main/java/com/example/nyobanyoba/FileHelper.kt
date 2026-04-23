package com.example.nyobanyoba

import android.content.Context

/**
 * Object pembantu (Helper) untuk menangani operasi baca dan tulis file
 * ke dalam penyimpanan internal (Internal Storage) aplikasi.
 */
object FileHelper {

    /**
     * Fungsi untuk menyimpan data ke dalam file di penyimpanan internal.
     * @param fileModel Objek yang berisi nama file dan data teks yang akan disimpan.
     * @param context Context aplikasi untuk mengakses sistem file.
     */
    fun writeToFile(fileModel: FileModel, context: Context) {
        // Menggunakan openFileOutput untuk membuat/membuka file secara private
        context.openFileOutput(fileModel.fileName, Context.MODE_PRIVATE).use { outputStream ->
            // Mengubah string data menjadi ByteArray dan menulisnya ke file
            outputStream.write(fileModel.data?.toByteArray())
        }
    }

    /**
     * Fungsi untuk membaca isi data dari sebuah file di penyimpanan internal.
     * @param context Context aplikasi untuk mengakses sistem file.
     * @param fileName Nama file yang ingin dibaca.
     * @return Mengembalikan objek FileModel yang berisi nama file dan isi datanya.
     */
    fun readFromFile(context: Context, fileName: String): FileModel {
        // Membuka file input, menggunakan BufferedReader untuk membaca baris demi baris
        val data = context.openFileInput(fileName).bufferedReader().useLines { lines ->
            // Menggabungkan setiap baris teks menjadi satu string utuh
            lines.fold("") { accumulator, text ->
                if (accumulator.isEmpty()) text else "$accumulator\n$text"
            }
        }
        return FileModel(fileName, data)
    }
}
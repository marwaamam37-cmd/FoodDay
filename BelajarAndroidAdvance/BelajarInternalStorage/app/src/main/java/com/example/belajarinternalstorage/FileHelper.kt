package com.example.belajarinternalstorage

import android.content.Context

object FileHelper {
    //fungsi untuk MENYIMPAN file ke internal storage
    fun writeToFile(fileModel: FileModel, context: Context) {
        context.openFileOutput(fileModel.fileName, Context.MODE_PRIVATE).use {
            it.write(fileModel.data?.toByteArray())
        }
    }

    //fungsi untuk MEMBACA file dari internal storage
    fun readFromFile(context: Context, fileName: String): FileModel {
        val data = context.openFileInput(fileName)
            .bufferedReader()
            .useLines { lines ->
                lines.fold("") { some, text ->
                    "$some\n$text"
                }
            }
        return FileModel(fileName, data)
    }
}
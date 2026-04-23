package com.example.belajarunittest

class MainViewModel(private val modelBalok: ModelBalok) {
    fun hitungKelilingRusuk() = modelBalok.hitungKelilingRusuk()
    fun hitungLuasPermukaan() = modelBalok.hitungLuasPermukaan()
    fun hitungVolume() = modelBalok.hitungVolume()
    fun simpanUkuran(w: Double, l: Double, h: Double) {
        modelBalok.simpanUkuran(w, l, h)
    }
}
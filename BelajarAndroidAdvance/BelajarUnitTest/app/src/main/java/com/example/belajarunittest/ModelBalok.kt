package com.example.belajarunittest

class ModelBalok {
    private var lebar = 0.0
    private var panjang = 0.0
    private var tinggi = 0.0
    fun hitungVolume(): Double = panjang * lebar * tinggi
    fun hitungLuasPermukaan(): Double {
        val pl = panjang * lebar
        val pt = panjang * tinggi
        val lt = lebar * tinggi

        return 2 * (pl + pt + lt)
    }
    fun hitungKelilingRusuk(): Double = 4 * (panjang + lebar + tinggi)
    fun simpanUkuran(lebar: Double, panjang: Double, tinggi: Double) {
        this.lebar = lebar
        this.panjang = panjang
        this.tinggi = tinggi
    }
}
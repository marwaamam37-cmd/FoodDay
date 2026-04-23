package com.example.belajarunittest

import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`

class MainViewModelTest {
    private lateinit var mainViewModel: MainViewModel
    private lateinit var modelBalok: ModelBalok
    private val panjang = 12.0
    private val lebar = 7.0
    private val tinggi = 6.0
    private val volumeHarapan = 504.0
    private val luasPermukaanHarapan = 396.0
    private val kelilingRusukHarapan = 100.0

    @Before
    fun setUp() {
        modelBalok = mock(ModelBalok::class.java)
        mainViewModel = MainViewModel(modelBalok)
    }

    @Test
    fun hitungVolume() {
        modelBalok = ModelBalok()
        mainViewModel = MainViewModel(modelBalok)

        mainViewModel.simpanUkuran(lebar, panjang, tinggi)
        val hasil = mainViewModel.hitungVolume()

        assertEquals(volumeHarapan, hasil, 0.0001)
    }

    @Test
    fun hitungLuasPermukaan() {
        modelBalok = ModelBalok()
        mainViewModel = MainViewModel(modelBalok)

        mainViewModel.simpanUkuran(lebar, panjang, tinggi)
        val hasil = mainViewModel.hitungLuasPermukaan()

        assertEquals(luasPermukaanHarapan, hasil, 0.0001)
    }

    @Test
    fun hitungKelilingRusuk() {
        modelBalok = ModelBalok()
        mainViewModel = MainViewModel(modelBalok)

        mainViewModel.simpanUkuran(lebar, panjang, tinggi)
        val hasil = mainViewModel.hitungKelilingRusuk()

        assertEquals(kelilingRusukHarapan, hasil, 0.0001)
    }

    @Test
    fun mockVolume() {
        `when`(modelBalok.hitungVolume()).thenReturn(volumeHarapan)
        val hasil = mainViewModel.hitungVolume()
        verify(modelBalok).hitungVolume()
        assertEquals(volumeHarapan, hasil, 0.0001)
    }
}
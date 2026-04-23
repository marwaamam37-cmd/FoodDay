package com.example.belajarunittest

import androidx.test.core.app.ActivityScenario
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner
import org.junit.Before
import org.junit.runner.RunWith
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Test

@RunWith(AndroidJUnit4ClassRunner::class)
class MainActivityTest {
    private val lebar = "12.0"
    private val panjang = "7.0"
    private val tinggi = "6.0"
    private val volume = "504.0"
    private val keliling = "100.0"
    private val luasPermukaan = "396.0"

    private val emptyInput = ""
    private val fieldEmpty = "Field ini tidak boleh kosong"

    @Before
    fun setup(){
        ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun hitungKelilingRusuk() {
        onView(withId(R.id.et_panjang))
            .perform(typeText(panjang), closeSoftKeyboard())
        onView(withId(R.id.et_lebar))
            .perform(typeText(lebar), closeSoftKeyboard())
        onView(withId(R.id.et_tinggi))
            .perform(typeText(tinggi), closeSoftKeyboard())

        onView(withId(R.id.btn_simpan))
            .check(matches(isDisplayed()))
        onView(withId(R.id.btn_simpan))
            .perform(click())

        onView(withId(R.id.btn_hitung_keliling))
            .check(matches(isDisplayed()))
        onView(withId(R.id.btn_hitung_keliling))
            .perform(click())

        onView(withId(R.id.tv_hasil))
            .check(matches(isDisplayed()))
        onView(withId(R.id.tv_hasil))
            .check(matches(withText(keliling))
            )
    }

    @Test
    fun hitungVolume() {
        onView(withId(R.id.et_panjang))
            .perform(typeText(panjang), closeSoftKeyboard())
        onView(withId(R.id.et_lebar))
            .perform(typeText(lebar), closeSoftKeyboard())
        onView(withId(R.id.et_tinggi))
            .perform(typeText(tinggi), closeSoftKeyboard())
        onView(withId(R.id.btn_simpan))
            .check(matches(isDisplayed()))
        onView(withId(R.id.btn_simpan))
            .perform(click())
        onView(withId(R.id.btn_hitung_volume))
            .check(matches(isDisplayed()))
        onView(withId(R.id.btn_hitung_volume))
            .perform(click())
        onView(withId(R.id.tv_hasil))
            .check(matches(isDisplayed()))
        onView(withId(R.id.tv_hasil))
            .check(matches(withText(volume)))
    }
}
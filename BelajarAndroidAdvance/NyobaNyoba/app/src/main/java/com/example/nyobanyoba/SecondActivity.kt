package com.example.nyobanyoba

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nyobanyoba.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {
            val width = binding.etWidth.text.toString().trim()
            val length = binding.etLength.text.toString().trim()
            when {
                width.isEmpty() -> {
                    binding.etWidth.error = "Masih kosong"
                }
                length.isEmpty() -> {
                    binding.etLength.error = "Masih kosong"
                }
                else -> {
                    viewModel.kelilingPersegiPanjang(width.toInt(), length.toInt())
                    resultKelilingPanjang()
                }
            }
        }
    }
    private fun resultKelilingPanjang(){
        binding.tvResult.text = viewModel.result.toString()
    }
}
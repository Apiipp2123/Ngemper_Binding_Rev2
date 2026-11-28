package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS01OnboardingBinding

class S01OnboardingActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS01OnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS01OnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)

        binding.btnMasukKampus.setOnClickListener {
            startActivity(Intent(this, S02MasukAkunActivity::class.java))
        }
        binding.btnCaraKerja.setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
    }
}

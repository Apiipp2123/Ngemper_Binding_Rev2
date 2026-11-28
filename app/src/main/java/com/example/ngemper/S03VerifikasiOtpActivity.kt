package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS03VerifikasiOtpBinding

class S03VerifikasiOtpActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS03VerifikasiOtpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS03VerifikasiOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)

        binding.btnUbahAkun.setOnClickListener { finish() }
        binding.btnVerifikasiOtp.setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
    }
}

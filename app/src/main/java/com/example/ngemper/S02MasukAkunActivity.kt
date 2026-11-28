package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS02MasukAkunBinding

class S02MasukAkunActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS02MasukAkunBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS02MasukAkunBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)

        binding.btnBack.setOnClickListener { finish() }
        binding.btnKirimOtp.setOnClickListener {
            startActivity(Intent(this, S03VerifikasiOtpActivity::class.java))
        }
        binding.btnHubungiBapsi.setOnClickListener {
            startActivity(Intent(this, S24KesalahanOfflineActivity::class.java))
        }
    }
}

package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS13KonfirmasiPesananBinding

class S13KonfirmasiPesananActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS13KonfirmasiPesananBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS13KonfirmasiPesananBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Konfirmasi Pesanan")

        binding.btnKirimPermintaan.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
    }
}

package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS16PembatalanPesananBinding

class S16PembatalanPesananActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS16PembatalanPesananBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS16PembatalanPesananBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Pembatalan Pesanan")

        binding.btnKonfirmasiBatal.setOnClickListener {
            startActivity(Intent(this, S22RiwayatPerjalananActivity::class.java))
        }
        binding.btnTidakJadi.setOnClickListener { finish() }
    }
}

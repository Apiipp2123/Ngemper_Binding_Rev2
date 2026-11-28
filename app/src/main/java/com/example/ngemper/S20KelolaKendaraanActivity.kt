package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS20KelolaKendaraanBinding

class S20KelolaKendaraanActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS20KelolaKendaraanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS20KelolaKendaraanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Kelola Kendaraan")

        binding.btnSimpanKendaraan.setOnClickListener {
            startActivity(Intent(this, S23ProfilMahasiswaActivity::class.java))
        }
    }
}

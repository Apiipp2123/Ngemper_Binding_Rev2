package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS05UnggahKtmBinding

class S05UnggahKtmActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS05UnggahKtmBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS05UnggahKtmBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Unggah Foto KTM")

        binding.btnUbahProfil.setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        binding.stepTab1.setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        binding.btnAjukanVerifikasi.setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
        binding.stepTab3.setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
    }
}

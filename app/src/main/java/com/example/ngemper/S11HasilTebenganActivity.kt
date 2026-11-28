package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS11HasilTebenganBinding

class S11HasilTebenganActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS11HasilTebenganBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS11HasilTebenganBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Hasil Tebengan")
        setupBottomNav(binding.bottomNav, R.id.navCari)

        binding.btnUbahPencarian.setOnClickListener { finish() }
        binding.btnPilihRizky.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        binding.btnPilihDimas.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        binding.btnPilihFarhan.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
    }
}

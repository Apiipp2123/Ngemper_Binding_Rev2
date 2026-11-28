package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS04BiodataProfilBinding

class S04BiodataProfilActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS04BiodataProfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS04BiodataProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Profil & Verifikasi KTM")

        binding.btnLanjutKtm.setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        binding.stepTab2.setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        binding.stepTab3.setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
    }
}

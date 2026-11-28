package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS09PilihLokasiPetaBinding

class S09PilihLokasiPetaActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS09PilihLokasiPetaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS09PilihLokasiPetaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Pilih Titik di Peta")

        binding.btnKonfirmasiTitik.setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
    }
}

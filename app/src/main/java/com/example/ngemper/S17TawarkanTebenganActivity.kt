package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS17TawarkanTebenganBinding

class S17TawarkanTebenganActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS17TawarkanTebenganBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS17TawarkanTebenganBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Tawarkan Tebengan")

        binding.btnUbahRutePeta.setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        binding.btnPublikasikanTawaran.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
    }
}

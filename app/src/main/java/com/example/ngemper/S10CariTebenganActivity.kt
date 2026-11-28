package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS10CariTebenganBinding

class S10CariTebenganActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS10CariTebenganBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS10CariTebenganBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navCari)

        binding.btnPilihTitikJemput.setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        binding.btnPilihTitikTujuan.setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        binding.btnLihatHasilTebengan.setOnClickListener {
            startActivity(Intent(this, S11HasilTebenganActivity::class.java))
        }
    }
}

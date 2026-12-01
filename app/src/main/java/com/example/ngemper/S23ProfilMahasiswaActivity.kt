package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS23ProfilMahasiswaBinding

class S23ProfilMahasiswaActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS23ProfilMahasiswaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS23ProfilMahasiswaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupSimpleHeader(binding.headerSimple)
        setupBottomNav(binding.bottomNav, R.id.navProfil)

        binding.btnLihatKtm.setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        binding.cardMenuKendaraan.setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        binding.btnKeluarAkun.setOnClickListener {
            startActivity(Intent(this, S01OnboardingActivity::class.java))
        }
    }
}

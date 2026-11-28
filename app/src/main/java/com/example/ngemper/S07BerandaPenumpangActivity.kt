package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS07BerandaPenumpangBinding

class S07BerandaPenumpangActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS07BerandaPenumpangBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS07BerandaPenumpangBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navBeranda)

        binding.btnTiketTebengan.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        binding.btnPesananSaya.setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
        binding.btnPilihTitikPeta.setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        binding.btnCariTebenganSekarang.setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
        binding.tvLihatSemua.setOnClickListener {
            startActivity(Intent(this, S11HasilTebenganActivity::class.java))
        }
        binding.btnNebeng1.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        binding.btnNebeng2.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        binding.cardTebengan1.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        binding.cardTebengan2.setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
    }
}

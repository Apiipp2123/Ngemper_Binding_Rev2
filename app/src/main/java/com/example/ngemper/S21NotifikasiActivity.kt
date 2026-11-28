package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS21NotifikasiBinding

class S21NotifikasiActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS21NotifikasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS21NotifikasiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navNotifikasi)

        binding.cardNotifDiterima.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        binding.cardNotifPermintaan.setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        binding.cardNotifVerifikasi.setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
        binding.cardNotifPengingat.setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
    }
}

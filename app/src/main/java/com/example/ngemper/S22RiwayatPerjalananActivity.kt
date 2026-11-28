package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS22RiwayatPerjalananBinding

class S22RiwayatPerjalananActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS22RiwayatPerjalananBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS22RiwayatPerjalananBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navPesanan)

        binding.btnTabAktif.setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
        binding.btnNebengLagi1.setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
        binding.btnNebengLagi2.setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
    }
}

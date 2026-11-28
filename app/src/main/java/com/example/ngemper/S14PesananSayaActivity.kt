package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS14PesananSayaBinding

class S14PesananSayaActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS14PesananSayaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS14PesananSayaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navPesanan)

        binding.btnTabRiwayat.setOnClickListener {
            startActivity(Intent(this, S22RiwayatPerjalananActivity::class.java))
        }
        binding.btnBatalkanPesanan.setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        binding.btnLihatStatusLive.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
    }
}

package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS19PermintaanMasukBinding

class S19PermintaanMasukActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS19PermintaanMasukBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS19PermintaanMasukBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Permintaan Masuk")
        setupBottomNav(binding.bottomNav, R.id.navPesanan)

        binding.btnKeKelolaTawaran.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        binding.btnTerima1.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        binding.btnTolak1.setOnClickListener {
            startActivity(Intent(this, S08BerandaPengemudiActivity::class.java))
        }
        binding.btnTerima2.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        binding.btnTolak2.setOnClickListener {
            startActivity(Intent(this, S08BerandaPengemudiActivity::class.java))
        }
    }
}

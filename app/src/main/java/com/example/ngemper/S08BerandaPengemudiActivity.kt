package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS08BerandaPengemudiBinding

class S08BerandaPengemudiActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS08BerandaPengemudiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS08BerandaPengemudiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupTabHeader(binding.headerTab, isDriverMode = true)
        setupBottomNav(binding.bottomNav, R.id.navBeranda, isDriverMode = true)

        binding.btnAturKendaraan.setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        binding.cardKendaraanPengemudi.setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        binding.btnKelolaTawaran.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        binding.cardTawaranBerjalan.setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        binding.btnBuatTawaranBaru.setOnClickListener {
            startActivity(Intent(this, S17TawarkanTebenganActivity::class.java))
        }
    }
}

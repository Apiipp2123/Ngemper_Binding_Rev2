package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS18KelolaTawaranBinding

class S18KelolaTawaranActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS18KelolaTawaranBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS18KelolaTawaranBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupSimpleHeader(binding.headerSimple, isDriverMode = true)
        setupBottomNav(binding.bottomNav, isDriverMode = true)

        binding.btnLihatPetaJemput.setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        binding.btnBatalkanTawaran.setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
    }
}

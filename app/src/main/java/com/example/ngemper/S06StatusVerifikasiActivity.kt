package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS06StatusVerifikasiBinding

class S06StatusVerifikasiActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS06StatusVerifikasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS06StatusVerifikasiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Status Verifikasi Akun")

        binding.btnEksplorasiTamu.setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
        binding.btnPeriksaData.setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        binding.stepTab1.setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        binding.stepTab2.setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
    }
}

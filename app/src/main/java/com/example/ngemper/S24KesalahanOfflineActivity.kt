package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS24KesalahanOfflineBinding

class S24KesalahanOfflineActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS24KesalahanOfflineBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS24KesalahanOfflineBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Pusat Bantuan & Offline")

        binding.tabVerifikasiAkun.setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        binding.btnHubungkanKembali.setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
        binding.btnBukaPesananOffline.setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
    }
}

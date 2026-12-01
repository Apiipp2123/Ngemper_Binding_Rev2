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
        setupSimpleHeader(binding.headerSimple, isDriverMode = true)
        setupBottomNav(binding.bottomNav, isDriverMode = true)

        binding.btnChatPenumpang.setOnClickListener {
            startActivity(Intent(this, PesanChatActivity::class.java))
        }
        binding.btnBatalkanJemput.setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        binding.btnSelesaiJemput.setOnClickListener {
            startActivity(Intent(this, S08BerandaPengemudiActivity::class.java))
        }
    }
}

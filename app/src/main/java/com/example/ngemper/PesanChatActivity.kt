package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityPesanChatBinding

class PesanChatActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityPesanChatBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPesanChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupSimpleHeader(binding.headerSimple, isDriverMode = false)
        setupBottomNav(binding.bottomNav, R.id.navChat)

        binding.cardChat1.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        binding.cardChat2.setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
    }
}

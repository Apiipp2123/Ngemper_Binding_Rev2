package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS12DetailTebenganBinding

class S12DetailTebenganActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS12DetailTebenganBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS12DetailTebenganBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Detail Tebengan")

        binding.btnLanjutKonfirmasi.setOnClickListener {
            startActivity(Intent(this, S13KonfirmasiPesananActivity::class.java))
        }
    }
}

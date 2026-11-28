package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import com.example.ngemper.databinding.ActivityS15StatusPesananBinding

class S15StatusPesananActivity : BaseNgemperActivity() {

    private lateinit var binding: ActivityS15StatusPesananBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS15StatusPesananBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)
        setupStackHeader(binding.headerStack, "Status Pesanan Aktif")

        binding.btnBatalkanTebengan.setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        binding.btnKembaliBeranda.setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
    }
}

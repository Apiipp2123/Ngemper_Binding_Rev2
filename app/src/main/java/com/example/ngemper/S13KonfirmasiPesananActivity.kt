package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S13KonfirmasiPesananActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s13_konfirmasi_pesanan)
        setupInsets()
        setupStackHeader("Konfirmasi Pesanan")

        findViewById<View>(R.id.btnKirimPermintaan).setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
    }
}

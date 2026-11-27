package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S16PembatalanPesananActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s16_pembatalan_pesanan)
        setupInsets()
        setupStackHeader("Pembatalan Pesanan")

        findViewById<View>(R.id.btnKonfirmasiBatal).setOnClickListener {
            startActivity(Intent(this, S22RiwayatPerjalananActivity::class.java))
        }
        findViewById<View>(R.id.btnTidakJadi).setOnClickListener { finish() }
    }
}

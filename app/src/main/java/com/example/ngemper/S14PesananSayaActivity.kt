package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S14PesananSayaActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s14_pesanan_saya)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navPesanan)

        findViewById<View>(R.id.btnTabRiwayat).setOnClickListener {
            startActivity(Intent(this, S22RiwayatPerjalananActivity::class.java))
        }
        findViewById<View>(R.id.btnBatalkanPesanan).setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        findViewById<View>(R.id.btnLihatStatusLive).setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
    }
}

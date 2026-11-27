package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S18KelolaTawaranActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s18_kelola_tawaran)
        setupInsets()
        setupTabHeader(isDriverMode = true)
        setupBottomNav(R.id.navPesanan)

        findViewById<View>(R.id.btnLihatPermintaanMasuk).setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        findViewById<View>(R.id.btnUbahRuteJam).setOnClickListener {
            startActivity(Intent(this, S17TawarkanTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnBatalkanHariIni).setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
    }
}

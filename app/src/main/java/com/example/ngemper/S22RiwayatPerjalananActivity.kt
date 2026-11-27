package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S22RiwayatPerjalananActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s22_riwayat_perjalanan)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navPesanan)

        findViewById<View>(R.id.btnTabAktif).setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
        findViewById<View>(R.id.btnNebengLagi1).setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnNebengLagi2).setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
    }
}

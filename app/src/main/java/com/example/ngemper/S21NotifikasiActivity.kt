package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S21NotifikasiActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s21_notifikasi)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navNotifikasi)

        findViewById<View>(R.id.cardNotifDiterima).setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        findViewById<View>(R.id.cardNotifPermintaan).setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        findViewById<View>(R.id.cardNotifVerifikasi).setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
        findViewById<View>(R.id.cardNotifPengingat).setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
    }
}

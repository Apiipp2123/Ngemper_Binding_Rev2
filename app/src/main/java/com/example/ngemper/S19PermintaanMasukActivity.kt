package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S19PermintaanMasukActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s19_permintaan_masuk)
        setupInsets()
        setupStackHeader("Permintaan Masuk")
        setupBottomNav(R.id.navPesanan)

        findViewById<View>(R.id.btnKeKelolaTawaran).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        findViewById<View>(R.id.btnTerima1).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        findViewById<View>(R.id.btnTolak1).setOnClickListener {
            startActivity(Intent(this, S08BerandaPengemudiActivity::class.java))
        }
        findViewById<View>(R.id.btnTerima2).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        findViewById<View>(R.id.btnTolak2).setOnClickListener {
            startActivity(Intent(this, S08BerandaPengemudiActivity::class.java))
        }
    }
}

package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S08BerandaPengemudiActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s08_beranda_pengemudi)
        setupInsets()
        setupTabHeader(isDriverMode = true)
        setupBottomNav(R.id.navBeranda)

        findViewById<View>(R.id.btnAturKendaraan).setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        findViewById<View>(R.id.cardKendaraanPengemudi).setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        findViewById<View>(R.id.btnKelolaTawaran).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        findViewById<View>(R.id.cardTawaranBerjalan).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
        findViewById<View>(R.id.tvLihatPermintaan).setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        findViewById<View>(R.id.cardPermintaan1).setOnClickListener {
            startActivity(Intent(this, S19PermintaanMasukActivity::class.java))
        }
        findViewById<View>(R.id.btnBuatTawaranBaru).setOnClickListener {
            startActivity(Intent(this, S17TawarkanTebenganActivity::class.java))
        }
    }
}

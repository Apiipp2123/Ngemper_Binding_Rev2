package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S20KelolaKendaraanActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s20_kelola_kendaraan)
        setupInsets()
        setupStackHeader("Kelola Kendaraan")

        findViewById<View>(R.id.btnSimpanKendaraan).setOnClickListener {
            startActivity(Intent(this, S23ProfilMahasiswaActivity::class.java))
        }
    }
}

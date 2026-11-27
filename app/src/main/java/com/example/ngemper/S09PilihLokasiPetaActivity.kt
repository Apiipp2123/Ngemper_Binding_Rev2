package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S09PilihLokasiPetaActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s09_pilih_lokasi_peta)
        setupInsets()
        setupStackHeader("Pilih Titik di Peta")

        findViewById<View>(R.id.btnKonfirmasiTitik).setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
    }
}

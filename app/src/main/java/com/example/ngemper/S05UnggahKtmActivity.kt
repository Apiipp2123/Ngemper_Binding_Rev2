package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S05UnggahKtmActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s05_unggah_ktm)
        setupInsets()
        setupStackHeader("Unggah Foto KTM")

        findViewById<View>(R.id.btnUbahProfil).setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        findViewById<View>(R.id.stepTab1).setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        findViewById<View>(R.id.btnAjukanVerifikasi).setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
        findViewById<View>(R.id.stepTab3).setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
    }
}

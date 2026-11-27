package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S04BiodataProfilActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s04_biodata_profil)
        setupInsets()
        setupStackHeader("Profil & Verifikasi KTM")

        findViewById<View>(R.id.btnLanjutKtm).setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        findViewById<View>(R.id.stepTab2).setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        findViewById<View>(R.id.stepTab3).setOnClickListener {
            startActivity(Intent(this, S06StatusVerifikasiActivity::class.java))
        }
    }
}

package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S10CariTebenganActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s10_cari_tebengan)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navCari)

        findViewById<View>(R.id.btnPilihTitikJemput).setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        findViewById<View>(R.id.btnPilihTitikTujuan).setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        findViewById<View>(R.id.btnLihatHasilTebengan).setOnClickListener {
            startActivity(Intent(this, S11HasilTebenganActivity::class.java))
        }
    }
}

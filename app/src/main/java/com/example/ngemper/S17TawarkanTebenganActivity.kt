package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S17TawarkanTebenganActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s17_tawarkan_tebengan)
        setupInsets()
        setupStackHeader("Tawarkan Tebengan")

        findViewById<View>(R.id.btnUbahRutePeta).setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        findViewById<View>(R.id.btnPublikasikanTawaran).setOnClickListener {
            startActivity(Intent(this, S18KelolaTawaranActivity::class.java))
        }
    }
}

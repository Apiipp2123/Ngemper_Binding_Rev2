package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S11HasilTebenganActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s11_hasil_tebengan)
        setupInsets()
        setupStackHeader("Hasil Tebengan")
        setupBottomNav(R.id.navCari)

        findViewById<View>(R.id.btnUbahPencarian).setOnClickListener { finish() }
        findViewById<View>(R.id.btnPilihRizky).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnPilihDimas).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnPilihFarhan).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
    }
}

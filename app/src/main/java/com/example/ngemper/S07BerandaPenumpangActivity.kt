package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S07BerandaPenumpangActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s07_beranda_penumpang)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navBeranda)

        findViewById<View>(R.id.btnTiketTebengan).setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        findViewById<View>(R.id.btnPesananSaya).setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
        findViewById<View>(R.id.btnPilihTitikPeta).setOnClickListener {
            startActivity(Intent(this, S09PilihLokasiPetaActivity::class.java))
        }
        findViewById<View>(R.id.btnCariTebenganSekarang).setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
        findViewById<View>(R.id.tvLihatSemua).setOnClickListener {
            startActivity(Intent(this, S11HasilTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnNebeng1).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        findViewById<View>(R.id.btnNebeng2).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        findViewById<View>(R.id.cardTebengan1).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
        findViewById<View>(R.id.cardTebengan2).setOnClickListener {
            startActivity(Intent(this, S12DetailTebenganActivity::class.java))
        }
    }
}

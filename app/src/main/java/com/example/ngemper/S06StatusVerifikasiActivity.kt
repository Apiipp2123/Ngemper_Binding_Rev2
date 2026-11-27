package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S06StatusVerifikasiActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s06_status_verifikasi)
        setupInsets()
        setupStackHeader("Status Verifikasi Akun")

        findViewById<View>(R.id.btnEksplorasiTamu).setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
        findViewById<View>(R.id.btnPeriksaData).setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        findViewById<View>(R.id.stepTab1).setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
        findViewById<View>(R.id.stepTab2).setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
    }
}

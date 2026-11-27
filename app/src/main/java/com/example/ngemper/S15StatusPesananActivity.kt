package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S15StatusPesananActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s15_status_pesanan)
        setupInsets()
        setupStackHeader("Status Pesanan Aktif")

        findViewById<View>(R.id.btnBatalkanTebengan).setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        findViewById<View>(R.id.btnKembaliBeranda).setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
    }
}

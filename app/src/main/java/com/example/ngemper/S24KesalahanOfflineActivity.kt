package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S24KesalahanOfflineActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s24_kesalahan_offline)
        setupInsets()
        setupStackHeader("Pusat Bantuan & Offline")

        findViewById<View>(R.id.tabVerifikasiAkun).setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        findViewById<View>(R.id.btnHubungkanKembali).setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
        findViewById<View>(R.id.btnBukaPesananOffline).setOnClickListener {
            startActivity(Intent(this, S14PesananSayaActivity::class.java))
        }
    }
}

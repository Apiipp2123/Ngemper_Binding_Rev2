package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S12DetailTebenganActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s12_detail_tebengan)
        setupInsets()
        setupStackHeader("Detail Tebengan")

        findViewById<View>(R.id.btnLanjutKonfirmasi).setOnClickListener {
            startActivity(Intent(this, S13KonfirmasiPesananActivity::class.java))
        }
    }
}

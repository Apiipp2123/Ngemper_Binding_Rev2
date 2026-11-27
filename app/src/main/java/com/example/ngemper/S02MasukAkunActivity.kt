package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S02MasukAkunActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s02_masuk_akun)
        setupInsets()

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.btnKirimOtp).setOnClickListener {
            startActivity(Intent(this, S03VerifikasiOtpActivity::class.java))
        }
        findViewById<View>(R.id.btnHubungiBapsi).setOnClickListener {
            startActivity(Intent(this, S24KesalahanOfflineActivity::class.java))
        }
    }
}

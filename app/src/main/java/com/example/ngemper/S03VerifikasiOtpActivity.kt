package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S03VerifikasiOtpActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s03_verifikasi_otp)
        setupInsets()

        findViewById<View>(R.id.btnUbahAkun).setOnClickListener { finish() }
        findViewById<View>(R.id.btnVerifikasiOtp).setOnClickListener {
            startActivity(Intent(this, S04BiodataProfilActivity::class.java))
        }
    }
}

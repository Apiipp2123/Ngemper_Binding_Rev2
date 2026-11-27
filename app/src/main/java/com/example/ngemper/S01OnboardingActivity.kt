package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S01OnboardingActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s01_onboarding)
        setupInsets()

        findViewById<View>(R.id.btnMasukKampus).setOnClickListener {
            startActivity(Intent(this, S02MasukAkunActivity::class.java))
        }
        findViewById<View>(R.id.btnCaraKerja).setOnClickListener {
            startActivity(Intent(this, S07BerandaPenumpangActivity::class.java))
        }
    }
}

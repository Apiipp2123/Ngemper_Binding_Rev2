package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View

class S23ProfilMahasiswaActivity : BaseNgemperActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_s23_profil_mahasiswa)
        setupInsets()
        setupTabHeader(isDriverMode = false)
        setupBottomNav(R.id.navProfil)

        findViewById<View>(R.id.btnLihatKtm).setOnClickListener {
            startActivity(Intent(this, S05UnggahKtmActivity::class.java))
        }
        findViewById<View>(R.id.cardMenuKendaraan).setOnClickListener {
            startActivity(Intent(this, S20KelolaKendaraanActivity::class.java))
        }
        findViewById<View>(R.id.menuKeamanan).setOnClickListener {
            startActivity(Intent(this, S03VerifikasiOtpActivity::class.java))
        }
        findViewById<View>(R.id.menuRiwayat).setOnClickListener {
            startActivity(Intent(this, S22RiwayatPerjalananActivity::class.java))
        }
        findViewById<View>(R.id.menuBantuanOffline).setOnClickListener {
            startActivity(Intent(this, S24KesalahanOfflineActivity::class.java))
        }
        findViewById<View>(R.id.btnKeluarAkun).setOnClickListener {
            startActivity(Intent(this, S01OnboardingActivity::class.java))
        }
    }
}

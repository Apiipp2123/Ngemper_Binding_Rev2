package com.example.ngemper

import android.content.Intent
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

open class BaseNgemperActivity : AppCompatActivity() {

    protected fun setupInsets() {
        enableEdgeToEdge()
        findViewById<View>(R.id.main)?.let { root ->
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }

    protected fun navigateTo(target: Class<out AppCompatActivity>) {
        if (this::class.java == target) return
        startActivity(Intent(this, target))
    }

    protected fun setupStackHeader(title: String) {
        findViewById<TextView>(R.id.tvHeaderTitle)?.text = title
        findViewById<View>(R.id.btnBack)?.setOnClickListener { finish() }
        findViewById<View>(R.id.btnHeaderProfile)?.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }
    }

    protected fun setupTabHeader(isDriverMode: Boolean = false) {
        val btnPenumpang = findViewById<TextView>(R.id.btnRolePenumpang)
        val btnPengemudi = findViewById<TextView>(R.id.btnRolePengemudi)

        if (isDriverMode) {
            btnPenumpang?.background = null
            btnPenumpang?.setTextColor(ContextCompat.getColor(this, R.color.on_surface_variant))
            btnPengemudi?.setBackgroundResource(R.drawable.bg_pill_white)
            btnPengemudi?.setTextColor(ContextCompat.getColor(this, R.color.primary_container))
        } else {
            btnPenumpang?.setBackgroundResource(R.drawable.bg_pill_white)
            btnPenumpang?.setTextColor(ContextCompat.getColor(this, R.color.primary_container))
            btnPengemudi?.background = null
            btnPengemudi?.setTextColor(ContextCompat.getColor(this, R.color.on_surface_variant))
        }

        btnPenumpang?.setOnClickListener { navigateTo(S07BerandaPenumpangActivity::class.java) }
        btnPengemudi?.setOnClickListener { navigateTo(S08BerandaPengemudiActivity::class.java) }
        findViewById<View>(R.id.btnHeaderProfile)?.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }
    }

    protected fun setupBottomNav(activeTabId: Int = -1) {
        findViewById<View>(R.id.navBeranda)?.setOnClickListener {
            navigateTo(S07BerandaPenumpangActivity::class.java)
        }
        findViewById<View>(R.id.navCari)?.setOnClickListener {
            navigateTo(S10CariTebenganActivity::class.java)
        }
        findViewById<View>(R.id.navPesanan)?.setOnClickListener {
            navigateTo(S14PesananSayaActivity::class.java)
        }
        findViewById<View>(R.id.navNotifikasi)?.setOnClickListener {
            navigateTo(S21NotifikasiActivity::class.java)
        }
        findViewById<View>(R.id.navProfil)?.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }

        val activeColor = ContextCompat.getColor(this, R.color.primary_container)
        when (activeTabId) {
            R.id.navBeranda -> findViewById<TextView>(R.id.tvNavBeranda)?.setTextColor(activeColor)
            R.id.navCari -> findViewById<TextView>(R.id.tvNavCari)?.setTextColor(activeColor)
            R.id.navPesanan -> findViewById<TextView>(R.id.tvNavPesanan)?.setTextColor(activeColor)
            R.id.navNotifikasi -> findViewById<TextView>(R.id.tvNavNotifikasi)?.setTextColor(activeColor)
            R.id.navProfil -> findViewById<TextView>(R.id.tvNavProfil)?.setTextColor(activeColor)
        }
    }
}

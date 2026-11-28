package com.example.ngemper

import android.content.Intent
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ngemper.databinding.LayoutBottomNavBinding
import com.example.ngemper.databinding.LayoutHeaderStackBinding
import com.example.ngemper.databinding.LayoutHeaderTabBinding

open class BaseNgemperActivity : AppCompatActivity() {

    protected fun setupInsets(rootView: View) {
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    protected fun navigateTo(target: Class<out AppCompatActivity>) {
        if (this::class.java == target) return
        startActivity(Intent(this, target))
    }

    protected fun setupStackHeader(headerBinding: LayoutHeaderStackBinding, title: String) {
        headerBinding.tvHeaderTitle.text = title
        headerBinding.btnBack.setOnClickListener { finish() }
        headerBinding.btnHeaderProfile.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }
    }

    protected fun setupTabHeader(
        headerBinding: LayoutHeaderTabBinding,
        isDriverMode: Boolean = false
    ) {
        if (isDriverMode) {
            headerBinding.btnRolePenumpang.background = null
            headerBinding.btnRolePenumpang.setTextColor(
                ContextCompat.getColor(this, R.color.on_surface_variant)
            )
            headerBinding.btnRolePengemudi.setBackgroundResource(R.drawable.bg_pill_white)
            headerBinding.btnRolePengemudi.setTextColor(
                ContextCompat.getColor(this, R.color.primary_container)
            )
        } else {
            headerBinding.btnRolePenumpang.setBackgroundResource(R.drawable.bg_pill_white)
            headerBinding.btnRolePenumpang.setTextColor(
                ContextCompat.getColor(this, R.color.primary_container)
            )
            headerBinding.btnRolePengemudi.background = null
            headerBinding.btnRolePengemudi.setTextColor(
                ContextCompat.getColor(this, R.color.on_surface_variant)
            )
        }

        headerBinding.btnRolePenumpang.setOnClickListener {
            navigateTo(S07BerandaPenumpangActivity::class.java)
        }
        headerBinding.btnRolePengemudi.setOnClickListener {
            navigateTo(S08BerandaPengemudiActivity::class.java)
        }
        headerBinding.btnHeaderProfile.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }
    }

    protected fun setupBottomNav(navBinding: LayoutBottomNavBinding, activeTabId: Int = -1) {
        navBinding.navBeranda.setOnClickListener {
            navigateTo(S07BerandaPenumpangActivity::class.java)
        }
        navBinding.navCari.setOnClickListener {
            navigateTo(S10CariTebenganActivity::class.java)
        }
        navBinding.navPesanan.setOnClickListener {
            navigateTo(S14PesananSayaActivity::class.java)
        }
        navBinding.navNotifikasi.setOnClickListener {
            navigateTo(S21NotifikasiActivity::class.java)
        }
        navBinding.navProfil.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }

        val activeColor = ContextCompat.getColor(this, R.color.primary_container)
        when (activeTabId) {
            R.id.navBeranda -> navBinding.tvNavBeranda.setTextColor(activeColor)
            R.id.navCari -> navBinding.tvNavCari.setTextColor(activeColor)
            R.id.navPesanan -> navBinding.tvNavPesanan.setTextColor(activeColor)
            R.id.navNotifikasi -> navBinding.tvNavNotifikasi.setTextColor(activeColor)
            R.id.navProfil -> navBinding.tvNavProfil.setTextColor(activeColor)
        }
    }
}

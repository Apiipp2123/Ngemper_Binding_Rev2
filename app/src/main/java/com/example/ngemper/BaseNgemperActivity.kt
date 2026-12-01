package com.example.ngemper

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Typeface
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.ImageViewCompat
import com.example.ngemper.databinding.LayoutBottomNavBinding
import com.example.ngemper.databinding.LayoutHeaderSimpleBinding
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

    protected fun setupSimpleHeader(
        headerBinding: LayoutHeaderSimpleBinding,
        isDriverMode: Boolean = false
    ) {
        headerBinding.btnBack.setOnClickListener { finish() }
        headerBinding.btnTopCari.visibility = if (isDriverMode) View.GONE else View.VISIBLE
        headerBinding.btnTopCari.setOnClickListener {
            navigateTo(S10CariTebenganActivity::class.java)
        }
        headerBinding.btnTopPesanan.setOnClickListener {
            val intent = Intent(this, S14PesananSayaActivity::class.java)
            intent.putExtra(S14PesananSayaActivity.EXTRA_DRIVER_MODE, isDriverMode)
            startActivity(intent)
        }
        headerBinding.btnTopNotifikasi.setOnClickListener {
            navigateTo(S21NotifikasiActivity::class.java)
        }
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
            headerBinding.btnTopCari.visibility = View.GONE
        } else {
            headerBinding.btnRolePenumpang.setBackgroundResource(R.drawable.bg_pill_white)
            headerBinding.btnRolePenumpang.setTextColor(
                ContextCompat.getColor(this, R.color.primary_container)
            )
            headerBinding.btnRolePengemudi.background = null
            headerBinding.btnRolePengemudi.setTextColor(
                ContextCompat.getColor(this, R.color.on_surface_variant)
            )
            headerBinding.btnTopCari.visibility = View.VISIBLE
        }

        headerBinding.btnRolePenumpang.setOnClickListener {
            navigateTo(S07BerandaPenumpangActivity::class.java)
        }
        headerBinding.btnRolePengemudi.setOnClickListener {
            navigateTo(S08BerandaPengemudiActivity::class.java)
        }
        headerBinding.btnTopCari.setOnClickListener {
            navigateTo(S10CariTebenganActivity::class.java)
        }
        headerBinding.btnTopPesanan.setOnClickListener {
            val intent = Intent(this, S14PesananSayaActivity::class.java)
            intent.putExtra(S14PesananSayaActivity.EXTRA_DRIVER_MODE, isDriverMode)
            startActivity(intent)
        }
        headerBinding.btnTopNotifikasi.setOnClickListener {
            navigateTo(S21NotifikasiActivity::class.java)
        }
    }

    protected fun setupBottomNav(
        navBinding: LayoutBottomNavBinding,
        activeTabId: Int = -1,
        isDriverMode: Boolean = false
    ) {
        navBinding.navBeranda.setOnClickListener {
            val homeTarget = if (isDriverMode) {
                S08BerandaPengemudiActivity::class.java
            } else {
                S07BerandaPenumpangActivity::class.java
            }
            navigateTo(homeTarget)
        }
        navBinding.navChat.setOnClickListener {
            navigateTo(PesanChatActivity::class.java)
        }
        navBinding.navProfil.setOnClickListener {
            navigateTo(S23ProfilMahasiswaActivity::class.java)
        }

        val activeColor = ContextCompat.getColor(this, R.color.primary_container)
        val inactiveColor = ContextCompat.getColor(this, R.color.outline)

        fun applyTabState(
            isActive: Boolean,
            icon: ImageView,
            label: TextView,
            indicator: View
        ) {
            val color = if (isActive) activeColor else inactiveColor
            ImageViewCompat.setImageTintList(icon, ColorStateList.valueOf(color))
            label.setTextColor(color)
            label.setTypeface(null, if (isActive) Typeface.BOLD else Typeface.NORMAL)
            indicator.visibility = if (isActive) View.VISIBLE else View.INVISIBLE
        }

        applyTabState(
            activeTabId == R.id.navBeranda,
            navBinding.ivNavBeranda,
            navBinding.tvNavBeranda,
            navBinding.indNavBeranda
        )
        applyTabState(
            activeTabId == R.id.navChat,
            navBinding.ivNavChat,
            navBinding.tvNavChat,
            navBinding.indNavChat
        )
        applyTabState(
            activeTabId == R.id.navProfil,
            navBinding.ivNavProfil,
            navBinding.tvNavProfil,
            navBinding.indNavProfil
        )
    }
}

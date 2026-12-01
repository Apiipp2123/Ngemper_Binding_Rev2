package com.example.ngemper

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.ngemper.databinding.ActivityS14PesananSayaBinding

class S14PesananSayaActivity : BaseNgemperActivity() {

    companion object {
        const val EXTRA_DRIVER_MODE = "extra_driver_mode"
    }

    private lateinit var binding: ActivityS14PesananSayaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityS14PesananSayaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupInsets(binding.main)

        val isDriverMode = intent.getBooleanExtra(EXTRA_DRIVER_MODE, false)
        setupSimpleHeader(binding.headerSimple, isDriverMode = isDriverMode)
        setupBottomNav(binding.bottomNav, isDriverMode = isDriverMode)

        if (isDriverMode) {
            binding.chipBerlangsung.visibility = View.GONE
            binding.cardBerlangsung.visibility = View.GONE
        }

        fun selectFilter(selected: TextView) {
            val chips = listOf(
                binding.chipSemua,
                binding.chipBerlangsung,
                binding.chipSelesai,
                binding.chipDibatalkan
            )
            val activeText = ContextCompat.getColor(this, R.color.on_primary)
            val inactiveText = ContextCompat.getColor(this, R.color.on_surface_variant)

            chips.forEach { chip ->
                if (chip == selected) {
                    chip.setBackgroundResource(R.drawable.bg_pill_primary)
                    chip.setTextColor(activeText)
                } else {
                    chip.setBackgroundResource(R.drawable.bg_pill_neutral)
                    chip.setTextColor(inactiveText)
                }
            }

            binding.cardBerlangsung.visibility =
                if (!isDriverMode && (selected == binding.chipSemua || selected == binding.chipBerlangsung)) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
            binding.cardSelesai.visibility =
                if (selected == binding.chipSemua || selected == binding.chipSelesai) View.VISIBLE else View.GONE
            binding.cardDibatalkan.visibility =
                if (selected == binding.chipSemua || selected == binding.chipDibatalkan) View.VISIBLE else View.GONE
        }

        binding.chipSemua.setOnClickListener { selectFilter(binding.chipSemua) }
        binding.chipBerlangsung.setOnClickListener { selectFilter(binding.chipBerlangsung) }
        binding.chipSelesai.setOnClickListener { selectFilter(binding.chipSelesai) }
        binding.chipDibatalkan.setOnClickListener { selectFilter(binding.chipDibatalkan) }

        binding.btnBatalkanPesanan.setOnClickListener {
            startActivity(Intent(this, S16PembatalanPesananActivity::class.java))
        }
        binding.btnLihatStatusLive.setOnClickListener {
            startActivity(Intent(this, S15StatusPesananActivity::class.java))
        }
        binding.btnNebengLagi.setOnClickListener {
            startActivity(Intent(this, S10CariTebenganActivity::class.java))
        }
    }
}

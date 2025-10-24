package com.example.a5prak

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private var level = 1
    private var bonus = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvLevel: TextView = findViewById(R.id.tvLevel)
        val tvBonus: TextView = findViewById(R.id.tvBonus)
        val tvTotalPower: TextView = findViewById(R.id.tvTotalPower)
        val btnIncreaseLevel: Button = findViewById(R.id.btnIncreaseLevel)
        val btnDecreaseLevel: Button = findViewById(R.id.btnDecreaseLevel)
        val btnIncreaseBonus: Button = findViewById(R.id.btnIncreaseBonus)
        val btnDecreaseBonus: Button = findViewById(R.id.btnDecreaseBonus)
        val btnReset: Button = findViewById(R.id.btnReset)
        updateTotalPower(tvTotalPower)

        btnIncreaseLevel.setOnClickListener {
            level++
            tvLevel.text = level.toString()
            updateTotalPower(tvTotalPower)
        }

        btnDecreaseLevel.setOnClickListener {
            if (level > 1) {
                level--
                tvLevel.text = level.toString()
                updateTotalPower(tvTotalPower)
            }
        }

        btnIncreaseBonus.setOnClickListener {
            bonus++
            tvBonus.text = bonus.toString()
            updateTotalPower(tvTotalPower)
        }

        btnDecreaseBonus.setOnClickListener {
            if (bonus > 0) {
                bonus--
                tvBonus.text = bonus.toString()
                updateTotalPower(tvTotalPower)
            }
        }

        btnReset.setOnClickListener {
            level = 1
            bonus = 0
            tvLevel.text = level.toString()
            tvBonus.text = bonus.toString()
            updateTotalPower(tvTotalPower)
        }
    }

    private fun updateTotalPower(textView: TextView) {
        textView.text = (level + bonus).toString()
    }
}
package com.example.motomarketplace

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SzczegolyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_szczegoly)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvNazwa = findViewById<TextView>(R.id.tvNazwa)
        val tvOpis = findViewById<TextView>(R.id.tvOpis)
        val tvCena = findViewById<TextView>(R.id.tvCena)

        tvNazwa.text = intent.getStringExtra("nazwa")
        tvOpis.text = intent.getStringExtra("opis")
        tvCena.text = intent.getStringExtra("cena")

        val btnPowrot = findViewById<Button>(R.id.btnPowrot)
        btnPowrot.setOnClickListener {
            finish()
        }
    }
}

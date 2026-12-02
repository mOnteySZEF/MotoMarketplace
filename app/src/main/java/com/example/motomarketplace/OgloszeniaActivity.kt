package com.example.motomarketplace

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OgloszeniaActivity : AppCompatActivity() {

    val karty = arrayOf(R.id.ogloszenie1, R.id.ogloszenie2, R.id.ogloszenie3, R.id.ogloszenie4, R.id.ogloszenie5)
    val nazwy = arrayOf("BMW 330i G20", "BMW M3 E46", "BMW 530d F10", "BMW 320d E90", "BMW X5 xDrive30d")
    val opisy = arrayOf("2020 • 65 000 km • Benzyna", "2003 • 178 000 km • Benzyna", "2014 • 210 000 km • Diesel", "2010 • 245 000 km • Diesel", "2017 • 150 000 km • Diesel")
    val ceny = arrayOf("159 000 zł", "119 000 zł", "69 900 zł", "32 900 zł", "139 000 zł")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ogloszenia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        for (i in karty.indices) {
            findViewById<LinearLayout>(karty[i]).setOnClickListener {
                pokazOgloszenie(i)
            }
        }

        val etSzukaj = findViewById<EditText>(R.id.etSzukaj)
        val btnSzukaj = findViewById<Button>(R.id.btnSzukaj)
        btnSzukaj.setOnClickListener {
            szukaj(etSzukaj.text.toString())
        }

        val btnPowrot = findViewById<Button>(R.id.btnPowrot)
        btnPowrot.setOnClickListener {
            finish()
        }
    }

    fun pokazOgloszenie(numer: Int) {
        val intent = Intent(this, SzczegolyActivity::class.java)
        intent.putExtra("nazwa", nazwy[numer])
        intent.putExtra("opis", opisy[numer])
        intent.putExtra("cena", ceny[numer])
        startActivity(intent)
    }

    fun szukaj(tekst: String) {
        for (i in karty.indices) {
            val karta = findViewById<LinearLayout>(karty[i])
            if (nazwy[i].contains(tekst, true)) {
                karta.visibility = View.VISIBLE
            } else {
                karta.visibility = View.GONE
            }
        }
    }
}

package com.project.networkmonitor

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cari view dengan ID yang benar
        val cardPing = findViewById<androidx.cardview.widget.CardView>(R.id.card_ping)
        val cardTcp = findViewById<androidx.cardview.widget.CardView>(R.id.card_tcp)
        val cardHttp = findViewById<androidx.cardview.widget.CardView>(R.id.card_http)
        val cardHttps = findViewById<androidx.cardview.widget.CardView>(R.id.card_https)
        val navLogs = findViewById<android.widget.LinearLayout>(R.id.nav_logs)
        val navAbout = findViewById<android.widget.LinearLayout>(R.id.nav_about)

        // Setup click listeners
        cardPing?.setOnClickListener {
            Toast.makeText(this, "Ping Test Clicked", Toast.LENGTH_SHORT).show()
        }

        cardTcp?.setOnClickListener {
            Toast.makeText(this, "TCP Scan Clicked", Toast.LENGTH_SHORT).show()
        }

        cardHttp?.setOnClickListener {
            Toast.makeText(this, "HTTP Monitor Clicked", Toast.LENGTH_SHORT).show()
        }

        cardHttps?.setOnClickListener {
            Toast.makeText(this, "HTTPS Monitor Clicked", Toast.LENGTH_SHORT).show()
        }

        navLogs?.setOnClickListener {
            Toast.makeText(this, "Logs Page", Toast.LENGTH_SHORT).show()
        }

        navAbout?.setOnClickListener {
            Toast.makeText(this, "About Page", Toast.LENGTH_SHORT).show()
        }
    }
}
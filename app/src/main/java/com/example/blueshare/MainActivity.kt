package com.example.blueshare // <-- LINE 1 CHECK KARLENA

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Binding Views
        val tvFileName = findViewById<TextView>(R.id.tvFileName)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnSelect = findViewById<Button>(R.id.btnSelect)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        var isFileReady = false

        // 1. SELECT FILE BUTTON
        btnSelect.setOnClickListener {
            // Fake selection logic
            tvFileName.text = "Project_Final_v2.pdf (4.2 MB)"
            tvFileName.setTextColor(Color.parseColor("#FFFFFF"))
            tvStatus.text = "File Loaded. Ready."
            tvStatus.setTextColor(Color.parseColor("#58A6FF"))
            isFileReady = true
        }

        // 2. SEND BUTTON (Simulation)
        btnSend.setOnClickListener {
            if (isFileReady) {
                // UI Disable to prevent double clicks
                btnSend.isEnabled = false
                btnSelect.isEnabled = false
                progressBar.visibility = View.VISIBLE

                val handler = Handler(Looper.getMainLooper())

                // STEP 1: SCANNING
                tvStatus.text = "SCANNING ENVIRONMENT..."
                tvStatus.setTextColor(Color.parseColor("#8B949E"))

                // STEP 2: FOUND DEVICE
                handler.postDelayed({
                    tvStatus.text = "TARGET FOUND: GALAXY S24"
                    tvStatus.setTextColor(Color.parseColor("#E3B341")) // Yellow/Gold
                }, 2000)

                // STEP 3: SENDING
                handler.postDelayed({
                    tvStatus.text = "TRANSMITTING PACKETS..."
                    tvStatus.setTextColor(Color.parseColor("#58A6FF")) // Blue
                }, 4000)

                // STEP 4: SUCCESS
                handler.postDelayed({
                    tvStatus.text = "✔ TRANSFER COMPLETE"
                    tvStatus.setTextColor(Color.parseColor("#3FB950")) // Green
                    progressBar.visibility = View.INVISIBLE

                    // Reset Buttons
                    btnSend.isEnabled = true
                    btnSelect.isEnabled = true
                    Toast.makeText(this, "Data Sent Successfully", Toast.LENGTH_LONG).show()
                }, 7000)

            } else {
                Toast.makeText(this, "ERROR: No Payload Selected", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
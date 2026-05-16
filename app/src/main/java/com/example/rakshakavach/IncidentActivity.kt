package com.example.rakshakavach

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class IncidentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_incident)

        val btnEmergency =
            findViewById<Button>(R.id.btnEmergency)

        val btnBack =
            findViewById<Button>(R.id.btnBack)

        btnEmergency.setOnClickListener {

            Toast.makeText(
                this,
                "Emergency Alert Sent!",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnBack.setOnClickListener {

            finish()
        }
    }
}
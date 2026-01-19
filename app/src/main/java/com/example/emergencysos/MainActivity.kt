package com.example.emergencysos

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private val sosNumber = "7979958234" // change number here

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sosBtn = findViewById<Button>(R.id.btnSOS)

        sosBtn.setOnClickListener {
            if (checkPermission()) {
                sendSOS()
            } else {
                requestPermission()
            }
        }
    }

    private fun checkPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CALL_PHONE
        ) == PackageManager.PERMISSION_GRANTED &&
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.SEND_SMS
                ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.CALL_PHONE,
                Manifest.permission.SEND_SMS
            ),
            1
        )
    }

    private fun sendSOS() {
        // Call
        val callIntent = Intent(Intent.ACTION_CALL)
        callIntent.data = "tel:$sosNumber".toUri()
        startActivity(callIntent)

        // SMS (modern way)
        val smsManager = getSystemService(SmsManager::class.java)
        smsManager.sendTextMessage(
            sosNumber,
            null,
            "🚨 EMERGENCY! Please help me.",
            null,
            null
        )

        Toast.makeText(this, "SOS Sent!", Toast.LENGTH_SHORT).show()
    }
}

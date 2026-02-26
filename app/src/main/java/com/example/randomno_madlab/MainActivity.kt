package com.example.validatepanpincode

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.randomno_madlab.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.etPan)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {
            val pan = etPan.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            // Check if fields are empty
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validate PAN: Alphanumeric, 10 characters
            val panRegex = Regex("^[A-Z]{5}[0-9]{4}[A-Z]{1}$")
            if (!pan.matches(panRegex)) {
                Toast.makeText(this, "Invalid PAN Card Number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validate Pincode: Numeric, 6 digits
            val pinRegex = Regex("^[0-9]{6}$")
            if (!pincode.matches(pinRegex)) {
                Toast.makeText(this, "Invalid Pincode", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // If all validations pass
            Toast.makeText(this, "PAN & Pincode are valid!", Toast.LENGTH_SHORT).show()
        }
    }
}
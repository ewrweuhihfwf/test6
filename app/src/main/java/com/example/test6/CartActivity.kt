package com.example.test6

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private companion object {
        const val TAG = "CartActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(TAG, "onCreate started")

        try {
            setContentView(R.layout.activity_cart)
            Log.d(TAG, "setContentView successful")
        } catch (e: Exception) {
            Log.e(TAG, "Error in setContentView: ${e.message}", e)
            Toast.makeText(this, "Layout error: ${e.message}", Toast.LENGTH_LONG).show()
            return
        }

        Log.d(TAG, "Finding button...")
        val startShoppingButton: Button = findViewById(R.id.btn_start_shopping)

        if (startShoppingButton == null) {
            Log.e(TAG, "Button not found!")
            Toast.makeText(this, "Button not found!", Toast.LENGTH_SHORT).show()
            return
        }

        Log.d(TAG, "Button found successfully")
        startShoppingButton.setOnClickListener {
            Log.d(TAG, "Button clicked")
            try {
                val intent = Intent(this, ProductActivity::class.java)
                startActivity(intent)
                Toast.makeText(this, "Starting ProductActivity...", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Log.e(TAG, "Error starting ProductActivity: ${e.message}", e)
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        Log.d(TAG, "CartActivity created successfully")
    }
}

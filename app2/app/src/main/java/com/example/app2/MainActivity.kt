package com.example.app2

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonAllow = findViewById<Button>(R.id.buttonAllow)
        val buttonShow = findViewById<Button>(R.id.buttonShow)
        val buttonClose = findViewById<Button>(R.id.buttonClose)

        buttonAllow.setOnClickListener {
            buttonShow.isEnabled = true
        }

        buttonShow.setOnClickListener {
            buttonClose.visibility = View.VISIBLE
        }

        buttonClose.setOnClickListener {
            finish()
        }
    }
}
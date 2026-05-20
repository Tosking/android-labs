package com.example.app1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editInput = findViewById<EditText>(R.id.editInput)
        val textResult = findViewById<TextView>(R.id.textResult)

        val buttonCopy = findViewById<Button>(R.id.buttonCopy)
        val buttonClose = findViewById<Button>(R.id.buttonClose)

        buttonCopy.setOnClickListener {
            textResult.text = editInput.text.toString()
        }

        buttonClose.setOnClickListener {
            finish()
        }
    }
}
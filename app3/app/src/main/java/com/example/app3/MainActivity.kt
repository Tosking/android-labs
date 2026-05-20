package com.example.app3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.editNum1)
        val num2 = findViewById<EditText>(R.id.editNum2)

        val textResult = findViewById<TextView>(R.id.textResult)
        val textEqual = findViewById<TextView>(R.id.textEqual)
        val textOperand = findViewById<TextView>(R.id.textOperand)

        val plus = findViewById<Button>(R.id.buttonPlus)
        val minus = findViewById<Button>(R.id.buttonMinus)
        val mul = findViewById<Button>(R.id.buttonMul)
        val div = findViewById<Button>(R.id.buttonDiv)

        val buttonClose = findViewById<Button>(R.id.buttonClose)

        num1.addTextChangedListener { text ->
            textOperand.text = ""
            textEqual.text = ""
            textResult.text = ""
        }
        num2.addTextChangedListener { text ->
            textOperand.text = ""
            textEqual.text = ""
            textResult.text = ""
        }

        plus.setOnClickListener {
            calculate(num1, num2, textOperand, textResult, "+")
            textEqual.text = "="
        }
        minus.setOnClickListener {
            calculate(num1, num2, textOperand, textResult, "-")
            textEqual.text = "="
        }
        mul.setOnClickListener {
            calculate(num1, num2, textOperand, textResult, "*")
            textEqual.text = "="
        }
        div.setOnClickListener {
            calculate(num1, num2, textOperand, textResult, "/")
            textEqual.text = "="
        }

        buttonClose.setOnClickListener {
            finish()
        }
    }

    private fun calculate(
        num1: EditText,
        num2: EditText,
        operand: TextView,
        result: TextView,
        op: String
    ) {

        val a = num1.text.toString().toDoubleOrNull()
        val b = num2.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            operand.text = ""
            result.text = "Ошибка"
            return
        }

        val res = when (op) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> {
                if (b == 0.0) {
                    operand.text = ""
                    result.text = "error"
                    return
                }
                a / b
            }
            else -> 0.0
        }

        operand.text = op
        result.text = res.toString()
    }
}
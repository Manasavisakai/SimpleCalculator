package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)

        val addBtn = findViewById<Button>(R.id.addBtn)
        val subBtn = findViewById<Button>(R.id.subBtn)
        val mulBtn = findViewById<Button>(R.id.mulBtn)
        val divBtn = findViewById<Button>(R.id.divBtn)

        val resultText = findViewById<TextView>(R.id.resultText)

        fun calculate(operator: String) {

            val n1 = num1.text.toString().toDoubleOrNull()
            val n2 = num2.text.toString().toDoubleOrNull()

            if (n1 == null || n2 == null) {
                resultText.text = "Please enter valid numbers"
                return
            }

            val result = when (operator) {
                "+" -> n1 + n2
                "-" -> n1 - n2
                "*" -> n1 * n2
                "/" -> {
                    if (n2 != 0.0) n1 / n2
                    else {
                        resultText.text = "Cannot divide by zero"
                        return
                    }
                }
                else -> 0.0
            }

            resultText.text = "Result: $result"
        }

        addBtn.setOnClickListener { calculate("+") }
        subBtn.setOnClickListener { calculate("-") }
        mulBtn.setOnClickListener { calculate("*") }
        divBtn.setOnClickListener { calculate("/") }
    }
}

package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    internal lateinit var resultTextView: TextView
    internal lateinit var previousCalculationTextView: TextView
    internal var firstNumber = 0.0
    internal var operation = ""
    internal var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        previousCalculationTextView = findViewById(R.id.previousCalculationTextView)

        val btn0: Button = findViewById(R.id.btn0)
        val btn1: Button = findViewById(R.id.btn1)
        val btn2: Button = findViewById(R.id.btn2)
        val btn3: Button = findViewById(R.id.btn3)
        val btn4: Button = findViewById(R.id.btn4)
        val btn5: Button = findViewById(R.id.btn5)
        val btn6: Button = findViewById(R.id.btn6)
        val btn7: Button = findViewById(R.id.btn7)
        val btn8: Button = findViewById(R.id.btn8)
        val btn9: Button = findViewById(R.id.btn9)

        val add: Button = findViewById(R.id.btnADD)
        val sub: Button = findViewById(R.id.btnSub)
        val multi: Button = findViewById(R.id.btnMulti)
        val div: Button = findViewById(R.id.btnDivide)

        val equal: Button = findViewById(R.id.btnEquals)
        val backspace: Button = findViewById(R.id.btnBackspace)
        val clear: Button = findViewById(R.id.btnClear)
        val dot: Button = findViewById(R.id.btnDot)
        val percent: Button = findViewById(R.id.btnPercent)

        // number buttons
        btn0.setOnClickListener { appendNumber("0") }
        btn1.setOnClickListener { appendNumber("1") }
        btn2.setOnClickListener { appendNumber("2") }
        btn3.setOnClickListener { appendNumber("3") }
        btn4.setOnClickListener { appendNumber("4") }
        btn5.setOnClickListener { appendNumber("5") }
        btn6.setOnClickListener { appendNumber("6") }
        btn7.setOnClickListener { appendNumber("7") }
        btn8.setOnClickListener { appendNumber("8") }
        btn9.setOnClickListener { appendNumber("9") }
        dot.setOnClickListener { appendNumber(".") }
        percent.setOnClickListener { appendNumber("%") }

        // operations
        add.setOnClickListener { setOperation("+") }
        sub.setOnClickListener { setOperation("-") }
        multi.setOnClickListener { setOperation("x") }
        div.setOnClickListener { setOperation("÷") }

        // actions
        equal.setOnClickListener { calculateResult() }
        clear.setOnClickListener { clearCalculator() }
        backspace.setOnClickListener { deleteNum() }
    }
    // ---------------- FUNCTIONS INSIDE CLASS -----------------
    private fun setOperation(operator: String) {
        firstNumber = resultTextView.text.toString().toDouble()
        operation = operator
        isNewOperation = true
        previousCalculationTextView.text = "$firstNumber $operation"
        resultTextView.text = "0.0"
    }
    private fun appendNumber(number: String) {
        if (isNewOperation) {
            resultTextView.text = number
            isNewOperation = false
        } else {
            resultTextView.text = "${resultTextView.text}$number"
        }
    }
    private fun deleteNum() {
        val text = resultTextView.text.toString()

        if (text.isNotEmpty() && text != "0.0" && text != "Error") {
            resultTextView.text = text.dropLast(1)
        } else {
            Toast.makeText(this, "Invalid Operation", Toast.LENGTH_SHORT).show()
        }
    }
    private fun calculateResult() {
        try {
            val secondNumber = resultTextView.text.toString().toDouble()
            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "x" -> firstNumber * secondNumber
                "÷" -> firstNumber / secondNumber
                else -> secondNumber
            }
            previousCalculationTextView.text = "$firstNumber $operation $secondNumber ="
            resultTextView.text = result.toString()
            isNewOperation = true
        } catch (e: Exception) {
            resultTextView.text = "Error"
        }
    }
    private fun clearCalculator() {
        firstNumber = 0.0
        operation = ""
        isNewOperation = true
        resultTextView.text = "0.0"
        previousCalculationTextView.text = ""
    }
}

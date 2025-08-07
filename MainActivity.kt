package com.mimi.calc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var display: EditText
    private var input: String = ""
    private var operand1: Double? = null
    private var operator: String? = null
    private var isNewOperation = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { numberClicked((it as Button).text.toString()) }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("mod") }

        // Equal button
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }

        // Clear button
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
    }

    private fun numberClicked(number: String) {
        if (isNewOperation) {
            input = ""
            isNewOperation = false
        }
        input += number
        display.setText(input)
    }

    private fun operatorClicked(op: String) {
        if (input.isEmpty()) return
        operand1 = input.toDoubleOrNull()
        operator = op
        isNewOperation = true
    }

    private fun calculateResult() {
        if (operand1 == null || operator == null || input.isEmpty()) return

        val operand2 = input.toDoubleOrNull()
        if (operand2 == null) {
            display.setText("Error")
            return
        }

        val result = when (operator) {
            "+" -> operand1!! + operand2
            "-" -> operand1!! - operand2
            "*" -> operand1!! * operand2
            "/" -> if (operand2 != 0.0) operand1!! / operand2 else "Error"
            "mod" -> if (operand2 != 0.0) operand1!! % operand2 else "Error"
            else -> "Error"
        }

        display.setText(result.toString())
        input = result.toString()
        operand1 = null
        operator = null
        isNewOperation = true
    }

    private fun clear() {
        input = ""
        operand1 = null
        operator = null
        display.setText("")
        isNewOperation = false
    }
}

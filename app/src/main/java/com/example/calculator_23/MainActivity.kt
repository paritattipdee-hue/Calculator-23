package com.example.calculator_23

import android.os.Bundle
import android.view.Display
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOpration = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.txtDisplay)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        display = findViewById(R.id.txtDisplay)

        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,
        )
        //กำหนด event ให้ปุ่มตัวเลข
        for (id in numberButton) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        //เชื่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btnplus).setOnClickListener { operatorCliked("+") }
        findViewById<Button>(R.id.btnminus).setOnClickListener { operatorCliked("-") }
        findViewById<Button>(R.id.btnmultiply).setOnClickListener { operatorCliked("×") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorCliked("÷") }

        //เชื่อมโยงปุ่มพิเศษ
        findViewById<Button>(R.id.btnequal).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnpoint).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnplusminus).setOnClickListener { toggleSign() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { backspace() }
        findViewById<Button>(R.id.btnMod).setOnClickListener { modClick() }
    }

    private fun numberClicked(value: String) {
        if (isNewOpration) {
            display.text = ""
            isNewOpration = false
        }
        current += value
        display.text = current
    }

    private fun operatorCliked(op: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }

    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber + secondNumber
                "*" -> firstNumber + secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                else -> 0.0
            }
            //ถ้าหารด้วย 0
            display.text = if (result.isNaN()) "Cannot divied by zero" else result.toString()
            current = result.toString()
            isNewOpration = true
        }
    }

    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOpration = true
    }
    private fun addDot(){
        if (!current.contains(".")) {
            if (current.isEmpty()) current = "0"
            current+="."
            display.text = current
        }
    }

    private fun toggleSign() {
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }
    private fun backspace() {
        if (isNewOpration) return

        if (current.isNotEmpty()){
            current = current.dropLast(1)

            if ( current == "-" ||current.isNotEmpty()){
                current = ""
                display.text = "0"
            }else{
                display.text = current
            }
        }
    }

    private fun modClick(){
        if (current.isNotEmpty()){
            firstNumber = current.toDouble()
            operator = "%"
            current = ""
            isNewOpration = true
        }
    }

}
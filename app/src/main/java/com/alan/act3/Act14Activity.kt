package com.alan.act3

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Act14Activity : AppCompatActivity() {

    private lateinit var tvResult: TextView

    private var num1 = 0.0
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act14)

        tvResult = findViewById(R.id.tvResult)
    }

    fun numberClick(view: View) {
        val button = view as android.widget.Button
        tvResult.append(button.text)
    }

    fun operatorClick(view: View) {
        val button = view as android.widget.Button

        num1 = tvResult.text.toString().toDouble()
        operator = button.text.toString()
        tvResult.text = ""
    }

    fun equalClick(view: View) {

        val num2 = tvResult.text.toString().toDouble()
        var result = 0.0

        when (operator) {
            "+" -> result = num1 + num2
            "-" -> result = num1 - num2
            "x" -> result = num1 * num2
            "/" -> result = num1 / num2
        }

        tvResult.text = result.toString()
    }

    fun clearClick(view: View) {
        tvResult.text = ""
    }
}
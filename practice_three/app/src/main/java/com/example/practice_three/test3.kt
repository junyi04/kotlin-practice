package com.example.practice_three

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class test3 : AppCompatActivity() {
    lateinit var edit1 : EditText;  lateinit var edit2 : EditText
    lateinit var btnAdd : Button;   lateinit var btnSub : Button
    lateinit var btnMul : Button;   lateinit var btnDiv : Button

    lateinit var textResult : TextView
    lateinit var num1 : String; lateinit var num2 :  String
    var result : Int? = null
    var number : Int = 0
    var tictok : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act_main3)
        title = number.toString() + "회 계산기"

        edit1 = findViewById<EditText>(R.id.Edit1)
        edit2 = findViewById<EditText>(R.id.Edit2)

        btnAdd = findViewById<Button>(R.id.BtnAdd)
        btnSub = findViewById<Button>(R.id.BtnSub)
        btnMul = findViewById<Button>(R.id.BtnMul)
        btnDiv = findViewById<Button>(R.id.BtnDiv)

        edit1.setTextColor(Color.WHITE)
        edit2.setTextColor(Color.WHITE)

        textResult = findViewById<TextView>(R.id.TextResult)

        btnAdd.setOnTouchListener{ view, motionEvent ->
            if(motionEvent.action == MotionEvent.ACTION_DOWN) {
                num1 = edit1.text.toString()
                num2 = edit2.text.toString()

                if(num1.isNotEmpty() && num2.isNotEmpty()) {
                    val number1 = num1.toIntOrNull() ?: 0
                    val number2 = num2.toIntOrNull() ?: 0
                    result = number1 + number2
                    edit1.setText(result.toString())
                    edit2.setText("")
                    textResult.setText("계산 결과: " + result.toString())
                } else {
                    edit1.setText("오류")
                }
            }
            true
        }

        btnSub.setOnTouchListener{ view, motionEvent ->
            if(motionEvent.action == MotionEvent.ACTION_DOWN) {
                num1 = edit1.text.toString()
                num2 = edit2.text.toString()

                if(num1.isNotEmpty() && num2.isNotEmpty()) {
                    val number1 = num1.toIntOrNull() ?: 0
                    val number2 = num2.toIntOrNull() ?: 0
                    result = number1 - number2
                    edit1.setText(result.toString())
                    edit2.setText("")
                    textResult.setText("계산 결과: " + result.toString())

                } else {
                    edit1.setText("오류")
                }
            }
            true
        }

        btnMul.setOnTouchListener{ view, motionEvent ->
            if(motionEvent.action == MotionEvent.ACTION_DOWN) {
                num1 = edit1.text.toString()
                num2 = edit2.text.toString()

                if(num1.isNotEmpty() && num2.isNotEmpty()) {
                    val number1 = num1.toIntOrNull() ?: 0
                    val number2 = num2.toIntOrNull() ?: 0
                    result = number1 * number2
                    edit1.setText(result.toString())
                    edit2.setText("")
                    textResult.setText("계산 결과: " + result.toString())

                } else {
                    edit1.setText("오류")
                }
            }
            true
        }

        btnDiv.setOnTouchListener{ view, motionEvent ->
            if(motionEvent.action == MotionEvent.ACTION_DOWN) {
                num1 = edit1.text.toString()
                num2 = edit2.text.toString()

                if(num1.isNotEmpty() && num2.isNotEmpty()) {
                    val number1 = num1.toIntOrNull() ?: 0
                    val number2 = num2.toIntOrNull() ?: 0
                    result = number1 / number2
                    edit1.setText(result.toString())
                    edit2.setText("")
                    textResult.setText("계산 결과: " + result.toString())
                    
                } else {
                    edit1.setText("오류")
                }
            }
            true
        }

    }
}


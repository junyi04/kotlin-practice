package com.example.midterm_practice1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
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
        setContentView(R.layout.activity_main)
        title = number.toString() + "회 계산기"

        edit1 = findViewById<EditText>(R.id.Edit1)
        edit2 = findViewById<EditText>(R.id.Edit2)

        btnAdd = findViewById<Button>(R.id.BtnAdd)
        btnSub = findViewById<Button>(R.id.BtnSub)
        btnMul = findViewById<Button>(R.id.BtnMul)
        btnDiv = findViewById<Button>(R.id.BtnDiv)


        textResult = findViewById<TextView>(R.id.TextResult)

        

        btnAdd.setOnTouchListener{ view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    // 버튼 누를 때마다 형 변환을 해야하므로 밖에 선언 불가
                    // 밖에 선언하면, 아직 값을 받기 전이라 null로 인식
                    // Editable 타입이므로 먼저 문자열 변환 후, int형 변환 해줘야 함
                    var res1: String = edit1.text.toString()
                    var res2: String = edit2.text.toString()
                    
                    // 엘비스 연산자는 toInt() 사용 불가
                    // 앞의 값이 null일 때, 오른쪽을 실행하므로 그런 듯
                    val number1 = res1.toIntOrNull() ?: 0
                    val number2 = res2.toIntOrNull() ?: 0

                    number++
                    result = number1 + number2
                    textResult.text = "계산 결과 : $result"
                    
                    // Editable 타입에는 setText로 삽입 가능
                    edit1.setText("$result")
                    edit2.setText("")
                }
            }
            false
        }

        btnSub.setOnTouchListener{ view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    var res1: String = edit1.text.toString()
                    var res2: String = edit2.text.toString()
                    val number1 = res1.toIntOrNull() ?: 0
                    val number2 = res2.toIntOrNull() ?: 0

                    number++
                    result = number1 - number2
                    textResult.text = "계산 결과 : $result"

                    edit1.setText("$result")
                    edit2.setText("")
                }
            }
            false
        }

        btnMul.setOnTouchListener{ view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    var res1: String = edit1.text.toString()
                    var res2: String = edit2.text.toString()
                    val number1 = res1.toIntOrNull() ?: 0
                    val number2 = res2.toIntOrNull() ?: 0

                    number++
                    result = number1 * number2
                    textResult.text = "계산 결과 : $result"

                    edit1.setText("$result")
                    edit2.setText("")
                }
            }
            false
        }

        btnDiv.setOnTouchListener{ view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    var res1: String = edit1.text.toString()
                    var res2: String = edit2.text.toString()
                    val number1 = res1.toIntOrNull() ?: 0
                    val number2 = res2.toIntOrNull() ?: 0

                    number++
                    result = number1 / number2
                    textResult.text = "계산 결과 : $result"

                    edit1.setText("$result")
                    edit2.setText("")
                }
            }
            false
        }

    }
}


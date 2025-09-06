package com.example.practice_three

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class test1 : AppCompatActivity() {
    lateinit var btn1: Button
    lateinit var btn2: Button
    lateinit var btn3: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act_main1)
        title = "예제 2번"

        btn1 = findViewById<Button>(R.id.Btn1)
        btn2 = findViewById<Button>(R.id.Btn2)
        btn3 = findViewById<Button>(R.id.Btn3)

        btn1.setOnTouchListener{ view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    btn1.visibility = View.INVISIBLE
                    btn2.visibility = View.VISIBLE
                }
            }
            true
        }
        btn2.setOnTouchListener { view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    btn2.visibility = View.INVISIBLE
                    btn3.visibility = View.VISIBLE
                }
            }
            true
        }
        btn3.setOnTouchListener { view, motionEvent ->
            when(motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    btn3.visibility = View.INVISIBLE
                    btn1.visibility = View.VISIBLE
                }
            }
            true
        }
    }
}



// setOnTouchListener : View가 터치 이벤트를 받을 때 실행됨
// motionEvent : 터치 이벤트 정보
// MotionEvent.ACTION_DOWN : 버튼이 눌렸을 때
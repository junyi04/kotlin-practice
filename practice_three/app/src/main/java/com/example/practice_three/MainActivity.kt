package com.example.practice_three

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {
    lateinit var btnChanger : Button
    lateinit var linLayer : LinearLayout

    var number : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "예제 1"

        linLayer = findViewById(R.id.LinLay)
        btnChanger = findViewById(R.id.ChangeBtn)

        btnChanger.setOnTouchListener { view, motionEvent ->
            if (motionEvent.action == MotionEvent.ACTION_DOWN) {
                if (number == 0) {
                    linLayer.setBackgroundColor(Color.parseColor("#008000"))
                    number = 1
                }
                else if (number == 1) {
                    linLayer.setBackgroundColor(Color.parseColor("#0000FF"))
                    number = 2
                }
                else if (number == 2) {
                    linLayer.setBackgroundColor(Color.parseColor("#FF0000"))
                    number = 0
                }
                Log.d(number.toString(), "test")
            }
            false
        }
    }
}

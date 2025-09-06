package com.example.midterm_practice2

import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

import android.os.Bundle
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "fragment"

        var fragButton = findViewById<Button>(R.id.fragBut1)
        // Fragment를 관리하는 객체 선언
        val fragmentManager: FragmentManager = supportFragmentManager
        var onClicked = false
        fragButton.setOnClickListener{
            // fragment 화면이 생김
            if (onClicked) {
                onClicked = false
                // beginTransaction() -> Fragment 변경 작업 시작
                // findFragmentById() -> 붙어 있는 Fragment 찾기
                val transaction: FragmentTransaction = fragmentManager.beginTransaction()
                val frameLayout = supportFragmentManager.findFragmentById(R.id.fragment_content)
                transaction.remove(frameLayout!!).commit()
            }
            // fragment 화면이 없어짐
            else {
                onClicked = true
                // TODO: FragmentManager를 사용하여 Fragment를 추가
                val transaction: FragmentTransaction = fragmentManager.beginTransaction()
                transaction.add(R.id.fragment_content, One1Fragment()).commit()
            }
        }
    }
}


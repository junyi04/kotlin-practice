package com.example.practice_five

import android.app.Activity
import android.content.ContentUris
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SubActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sub2)

        val data = intent.getStringExtra("data")
        val btn: Button = findViewById(R.id.btn_sub)
        val ev = findViewById<EditText>(R.id.ev_sub)
        val res: TextView = findViewById(R.id.res_sub)
        res.text = "$data\n-send from main"

        btn.setOnClickListener {
            if (ev.text.isEmpty()) {
                Toast.makeText(this, "값을 입력해주세요", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data: String = ev.text.toString()
            // 결과만 전달하면 되기 때문에 Intent(this, MainActivity::class.java) 필요 X
            val intent = Intent()
            intent.putExtra("data", data)
            setResult(Activity.RESULT_OK, intent)
            // 현재 액티비티 종료하고 이전 화면으로 돌아가게 해줌
            finish()
        }
    }
}


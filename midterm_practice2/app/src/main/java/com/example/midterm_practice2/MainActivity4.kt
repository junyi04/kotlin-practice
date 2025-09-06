package com.example.midterm_practice2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import com.example.midterm_practice2.databinding.ActivityMain4Binding

class MainActivity4 : AppCompatActivity() {
    lateinit var toggle: ActionBarDrawerToggle 
    override fun onCreate(savedInstanceState: Bundle?) {
        var binding = ActivityMain4Binding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        // values/strings 파일에 있는 name 참고
        toggle = ActionBarDrawerToggle(this, binding.drawer,
            R.string.drawer_opened, R.string.drawer_closed)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // 햄버거 버튼이 보이게 해줌
        toggle.syncState() // UI와 동기화
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // TODO : Drawer 제어
        // 햄버거 버튼 클릭을 DrawToggle에게 넘겨줌
        if (toggle.onOptionsItemSelected(item)) {
            // 드로우 토글이 처리 했으면 true 반환해서 다른 동작 막음
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}


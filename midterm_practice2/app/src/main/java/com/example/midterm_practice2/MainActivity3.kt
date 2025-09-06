package com.example.midterm_practice2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.telephony.PhoneStateListener
import android.telephony.ServiceState
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.midterm_practice2.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "viewpager"
        // xml 파일 이름과 현재 파일 이름에 따라 다르게 설정
        val binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)
        // data를 시트트 형태로 받아올 준비
        val datas = mutableListOf<String>()
        for(i in 1..3){datas.add("Item $i")}

        // TODO : 뷰페이저에 어댑터를 연결, 방향 설정
        binding.viewpager.adapter = MyPagerAdapter(datas)
        binding.viewpager.orientation = ViewPager2.ORIENTATION_HORIZONTAL
    }
}


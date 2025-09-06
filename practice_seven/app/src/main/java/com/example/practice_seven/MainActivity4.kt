package com.example.practice_seven

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practice_seven.databinding.ActivityMain4Binding
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.EventListener
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlin.concurrent.timer

class MainActivity4 : AppCompatActivity() {
    private lateinit var binding: ActivityMain4Binding
    private val db = Firebase.firestore
    private var oSysMainLoop = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding 초기화
        binding = ActivityMain4Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Firestore 문서 참조
        val aDocRef = db.collection("player").document("test@gmail.com")

        // 실시간 데이터 읽기
        aDocRef.addSnapshotListener(EventListener<DocumentSnapshot> { snapshot, e ->
            if (snapshot != null && snapshot.exists()) {
                binding.textView.text = snapshot.data?.get("xLoc").toString()
            }
        })

        // 랜덤 값 주기적으로 저장
        if (oSysMainLoop == 0) {
            oSysMainLoop = 1
            timer(period = 1500, initialDelay = 1000) {
                if (oSysMainLoop != 1) {
                    this.cancel()
                }

                val aXLoc = hashMapOf("xLoc" to (0..100).random())
                db.collection("player").document("test@gmail.com").set(aXLoc)
                    .addOnSuccessListener {
                        // 성공 callback
                    }
                    .addOnFailureListener {
                        // 실패 callback
                    }
            }
        }
    }
}

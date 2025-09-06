package com.example.practice_six

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.practice_six.databinding.ActivityMain3Binding
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import java.text.DecimalFormat
import java.time.LocalTime
import kotlin.system.measureTimeMillis


class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        var binding = ActivityMain3Binding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.activityMain)
        title = "stopwatch"
        var isrunning = false
        var ispause = false
        val channel = Channel<String>()
        var h = 0; var m = 0; var s = 0
        binding.start.setOnClickListener {
            if (!isrunning) {
                isrunning = true
                ispause = false
                CoroutineScope(Dispatchers.Default).launch {
                    while (isrunning && !ispause) {
                        delay(1000)
                        s++
                        if (s == 60) {
                            s = 0
                            m++
                        }
                        if (m == 60) {
                            m = 0
                            h++
                        }
                        val timeStr = String.format("%02d:%02d:%02d", h, m, s)
                        channel.send(timeStr)
                    }
                }
            }
        }
        binding.stop.setOnClickListener {
            isrunning = false
            ispause = false
            h = 0
            m = 0
            s = 0
            channel.trySend("00:00:00")
        }
        binding.pause.setOnClickListener {
            ispause = true
        }
        binding.resume.setOnClickListener {
            if (isrunning && ispause) {
                ispause = false
                CoroutineScope(Dispatchers.Default).launch {
                    while (isrunning && !ispause) {
                        delay(1000)
                        s++
                        if (s == 60) {
                            s = 0; m++
                        }
                        if (m == 60) {
                            m = 0; h++
                        }
                        val timeStr = String.format("%02d:%02d:%02d", h, m, s)
                        channel.send(timeStr)
                    }
                }
            }
        }
        var mainScope = GlobalScope.launch(Dispatchers.Main) {
            channel.consumeEach {
                binding.time.text = "$it"
            }
        }
    }
}

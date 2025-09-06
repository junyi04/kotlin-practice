package com.example.midterm_practice3

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm_practice3.databinding.ActivityMain3Binding
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import java.text.DecimalFormat
import java.time.LocalTime


class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        var binding = ActivityMain3Binding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        var isrunning = false
        var ispause = false
        val channel = Channel<String>()
        var h = 0; var m = 0; var s = 0

        var job: Job? = null

        binding.start.setOnClickListener {
            if(!isrunning) {
                isrunning = true
                ispause = false
                job = CoroutineScope(Dispatchers.Default).launch {
                    while (isActive) {
                        if (!ispause) {
                            delay(1000L)
                            s++
                            if (s >= 60) {
                                s = 0
                                m++
                                if (m >= 60) {
                                    m = 0
                                    h++
                                }
                            }
                            val timeStr = String.format("%02d:%02d:%02d", h, m, s)
                            channel.send(timeStr)
                        }
                    }
                }
            }
        }
        binding.stop.setOnClickListener {
            isrunning = false
            ispause = false
            job?.cancel()
            h = 0; m = 0; s = 0
            binding.time.text = "00:00:00"
        }
        binding.pause.setOnClickListener {
            if (isrunning && !ispause) {
                ispause = true
            }
        }
        binding.resume.setOnClickListener {
            if (isrunning && ispause) {
                ispause = false
            }
        }
        var mainScope = GlobalScope.launch(Dispatchers.Main) {
            channel.consumeEach {
                binding.time.text = "$it"
            }
        }
    }
}

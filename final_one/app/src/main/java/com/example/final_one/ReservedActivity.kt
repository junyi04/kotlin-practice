package com.example.final_one

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.final_one.databinding.ActivityReservedBinding
import java.io.Serializable

// import kotlinx.android.synthetic.main.activity_main.btnClose
// import kotlinx.android.synthetic.main.activity_main.input1
// import kotlinx.android.synthetic.main.activity_main.input2
// import kotlinx.android.synthetic.main.activity_main.input3
// import kotlinx.android.synthetic.main.activity_main.input4
// import kotlinx.android.synthetic.main.activity_main.posterImageView
// import kotlinx.android.synthetic.main.activity_reserved.*

data class ReservedMovie (
    val _id: Int?,
    val name: String?,
    val poster_image: String?,
    val director: String?,
    val synopsis: String?,
    val reserved_time: String?
): Serializable

class ReservedActivity : AppCompatActivity() {
    lateinit var binding: ActivityReservedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        processIntent(intent)
        binding.btnClose.setOnClickListener() {
            finish()
        }
    }

    fun processIntent(intent: Intent?){
        val movies = intent?.getSerializableExtra("movies") as ArrayList<ReservedMovie>?
        val movie = movies?.get(0)
        if (movie != null){
            binding.posterImageView.setImageURI(Uri.parse(movie.poster_image))
            binding.input1.setText(movie.name)
            binding.input2.setText(movie.reserved_time)
            binding.input3.setText(movie.director)
            binding.input4.setText(movie.synopsis)
        } else {
            binding.input1.setText("null")
            binding.input2.setText("null")
            binding.input3.setText("null")
            binding.input4.setText("null")
        }
    }
}

package com.example.stopwatch

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.stopwatch.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: StopwatchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        viewModel.time.observe(this, Observer { seconds ->
            binding.timerText.text = seconds.toString()
        })

        binding.startButton.setOnClickListener {
            viewModel.startTimer()
        }

        binding.stopButton.setOnClickListener {
            viewModel.stopTimer()
        }
    }
}
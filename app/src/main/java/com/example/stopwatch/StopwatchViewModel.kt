package com.example.stopwatch

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.*
import kotlin.concurrent.timer

class StopwatchViewModel: ViewModel() {
    private val _time = MutableLiveData<Int>()
    val time: LiveData<Int> get() = _time

    private var timer: Timer? = null
    private var seconds = 0

    fun startTimer() {

        if (timer != null) return

        stopTimer()

        seconds = 0
        _time.postValue(seconds)


        timer = timer(initialDelay = 0, period = 1000) {
            seconds++
            _time.postValue(seconds)
        }
    }

    fun stopTimer() {
        timer?.cancel()
        timer = null
    }
}
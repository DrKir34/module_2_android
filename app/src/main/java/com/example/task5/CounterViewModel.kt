package com.example.task5

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class CounterViewModel : ViewModel() {

    var count by mutableIntStateOf(0)
        private set

    fun increment() {
        count++
    }
}
package com.example.myapplication
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
class BmiViewmodel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    val bmi: Float
        get() {
            val height = heightInput.toFloatOrNull() ?: 0.0f
            val weight = weightInput.toIntOrNull() ?: 0

            return if (weight > 0 && height > 0) {
                weight / (height * height)
            } else {
                0.0f
            }
        }
}
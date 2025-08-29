package com.example.simplequizgame

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private var randomNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etGuess = findViewById<EditText>(R.id.etGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val btnRestart = findViewById<Button>(R.id.btnRestart)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Function to start/restart the game
        fun startGame() {
            randomNumber = Random.nextInt(1, 101) // New random number
            tvResult.text = "Start guessing!"
            etGuess.text.clear()
        }

        // Initialize game
        startGame()

        // Handle Guess button
        btnGuess.setOnClickListener {
            val guessText = etGuess.text.toString()
            if (guessText.isNotEmpty()) {
                val guess = guessText.toInt()
                when {
                    guess < randomNumber -> tvResult.text = "Too low! Try again."
                    guess > randomNumber -> tvResult.text = "Too high! Try again."
                    else -> tvResult.text = "🎉 Correct! The number was $randomNumber"
                }
            } else {
                tvResult.text = "Please enter a number!"
            }
        }

        // Handle Restart button
        btnRestart.setOnClickListener {
            startGame()
        }
    }
}

package com.example.wordle

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var wordToGuess = FourLetterWordList.getRandomFourLetterWord()
    private var guessCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val guess1Value = findViewById<TextView>(R.id.guess1Value)
        val guess2Value = findViewById<TextView>(R.id.guess2Value)
        val guess3Value = findViewById<TextView>(R.id.guess3Value)

        val check1Value = findViewById<TextView>(R.id.check1Value)
        val check2Value = findViewById<TextView>(R.id.check2Value)
        val check3Value = findViewById<TextView>(R.id.check3Value)

        val guessInput = findViewById<EditText>(R.id.guessInput)
        val guessButton = findViewById<Button>(R.id.guessButton)
        val answerText = findViewById<TextView>(R.id.answerText)

        guessButton.setOnClickListener {
            if (guessCount >= 3) {
                Toast.makeText(this, "No more guesses", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val guess = guessInput.text.toString().trim().uppercase()

            if (guess.length != 4) {
                Toast.makeText(this, "Enter exactly 4 letters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (guessCount == 0) {
                guess1Value.text = guess
                check1Value.text = checkGuess(guess)
            } else if (guessCount == 1) {
                guess2Value.text = guess
                check2Value.text = checkGuess(guess)
            } else {
                guess3Value.text = guess
                check3Value.text = checkGuess(guess)
            }

            guessCount++
            guessInput.setText("")

            if (guessCount == 3) {
                answerText.text = wordToGuess
                guessButton.isEnabled = false
            }
        }
    }

    private fun checkGuess(guess: String) : String {
        var result = ""
        for (i in 0..3) {
            if (guess[i] == wordToGuess[i]) {
                result += "O"
            }
            else if (guess[i] in wordToGuess) {
                result += "+"
            }
            else {
                result += "X"
            }
        }
        return result
    }
}

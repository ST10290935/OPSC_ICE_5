package com.example.hangman

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val words = listOf("ANDROID", "KOTLIN", "HANGMAN", "DEVELOPER", "MOBILE")
    private lateinit var wordToGuess: String
    private lateinit var guessedWord: CharArray
    private var wrongGuesses = mutableListOf<Char>()
    private var maxWrong = 6

    private lateinit var tvWord: TextView
    private lateinit var tvWrongGuesses: TextView
    private lateinit var etLetter: EditText
    private lateinit var btnGuess: Button
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvWord = findViewById(R.id.tvWord)
        tvWrongGuesses = findViewById(R.id.tvWrongGuesses)
        etLetter = findViewById(R.id.etLetter)
        btnGuess = findViewById(R.id.btnGuess)
        tvStatus = findViewById(R.id.tvStatus)

        startGame()

        btnGuess.setOnClickListener {
            val letter = etLetter.text.toString().uppercase()
            if (letter.isEmpty() || letter.length != 1) {
                Toast.makeText(this, "Enter a single letter", Toast.LENGTH_SHORT).show()
            } else {
                guessLetter(letter[0])
            }
            etLetter.text.clear()
        }
    }

    private fun startGame() {
        wordToGuess = words[Random.nextInt(words.size)]
        guessedWord = CharArray(wordToGuess.length) { '_' }
        wrongGuesses.clear()
        tvWord.text = guessedWord.joinToString(" ")
        tvWrongGuesses.text = "Wrong guesses: "
        tvStatus.text = ""
    }

    private fun guessLetter(letter: Char) {
        if (guessedWord.contains(letter) || wrongGuesses.contains(letter)) {
            Toast.makeText(this, "You already guessed $letter", Toast.LENGTH_SHORT).show()
            return
        }

        if (wordToGuess.contains(letter)) {
            for (i in wordToGuess.indices) {
                if (wordToGuess[i] == letter) {
                    guessedWord[i] = letter
                }
            }
            tvWord.text = guessedWord.joinToString(" ")
        } else {
            wrongGuesses.add(letter)
            tvWrongGuesses.text = "Wrong guesses: ${wrongGuesses.joinToString(", ")}"
        }

        checkGameStatus()
    }

    private fun checkGameStatus() {
        if (!guessedWord.contains('_')) {
            tvStatus.text = "You won! 🎉"
            btnGuess.isEnabled = false
        } else if (wrongGuesses.size >= maxWrong) {
            tvStatus.text = "You lost! The word was $wordToGuess"
            btnGuess.isEnabled = false
        }
    }
}

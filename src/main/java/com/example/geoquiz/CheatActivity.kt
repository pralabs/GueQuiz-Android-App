package com.example.geoquiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

const val EXTRA_ANSWER_SHOWN = "com.example.geoquiz.answer_shown"

class CheatActivity : AppCompatActivity() {

    private lateinit var answerTextView: TextView
    private lateinit var showAnswerButton: Button

    private var answerIsTrue = false
    private var isAnswerShown = false // Tracks if they clicked the button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cheat)

        // 1. Get the answer passed from MainActivity
        answerIsTrue = intent.getBooleanExtra("EXTRA_ANSWER_IS_TRUE", false)

        // 2. Connect UI elements
        answerTextView = findViewById(R.id.answer_text_view)
        showAnswerButton = findViewById(R.id.show_answer_button)

        // 3. Restore the saved state if the phone was just rotated
        isAnswerShown = savedInstanceState?.getBoolean(KEY_WAS_CHEAT_SHOWN, false) ?: false

        // 4. THE FIX: If they already cheated before rotating, re-display the answer text!
        if (isAnswerShown) {
            val answerText = when {
                answerIsTrue -> "True"
                else -> "False"
            }
            answerTextView.text = answerText
            setAnswerShownResult(true)
        }

        // 5. Set up the button click listener
        showAnswerButton.setOnClickListener {
            val answerText = when {
                answerIsTrue -> "True"
                else -> "False"
            }
            answerTextView.text = answerText

            isAnswerShown = true // Update our tracker!
            setAnswerShownResult(true)
        }
    }

    // 6. This fires right before the phone rotates to pack our data into the "backpack"
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_WAS_CHEAT_SHOWN, isAnswerShown)
    }

    // 7. Helper function to send the cheating status back to MainActivity
    private fun setAnswerShownResult(isAnswerShown: Boolean) {
        val data = Intent().apply {
            putExtra(EXTRA_ANSWER_SHOWN, isAnswerShown)
        }
        setResult(Activity.RESULT_OK, data)
    }

    // 8. The key used to safely store our variable in the saved bundle
    companion object {
        private const val KEY_WAS_CHEAT_SHOWN = "was_cheat_shown"
    }
}
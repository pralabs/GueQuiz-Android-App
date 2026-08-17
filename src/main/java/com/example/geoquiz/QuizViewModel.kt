package com.example.geoquiz

import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {

    // 1. Move the question bank here
    val questionBank = listOf(
        Question(R.string.question_australia, true),
        Question(R.string.question_oceans, true),
        Question(R.string.question_mideast, false),
        Question(R.string.question_africa, false),
        Question(R.string.question_asia, true)
    )

    // 2. Move the current index here
    var currentIndex = 0

    // 3. Move the anti-cheat tracking array here so it survives rotation!
    val isCheaterList = BooleanArray(5)

    // Helper functions to get data for the current question
    val currentQuestionAnswer: Boolean
        get() = questionBank[currentIndex].answer

    val currentQuestionTextResId: Int
        get() = questionBank[currentIndex].textResId
}
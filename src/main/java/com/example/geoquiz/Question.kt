package com.example.geoquiz

import androidx.annotation.StringRes

// This data class holds two pieces of info: the text of the question, and the correct answer.
data class Question(@StringRes val textResId: Int, val answer: Boolean)
package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

// Step 01
@JsonClass(generateAdapter = true)
data class QuestionResponseDto(
    val id: String?,
    val question: String,
    val answer: String,
)


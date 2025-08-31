package com.ea.eaapp.features.profile.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddQuestionRequestDto(
    val question: String
)
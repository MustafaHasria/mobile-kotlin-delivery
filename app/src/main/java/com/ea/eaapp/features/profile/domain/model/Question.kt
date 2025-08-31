package com.ea.eaapp.features.profile.domain.model

data class Question(
    val id: String,
    val question: String,
    val answer: String,
    var isExpanded: Boolean = false
)
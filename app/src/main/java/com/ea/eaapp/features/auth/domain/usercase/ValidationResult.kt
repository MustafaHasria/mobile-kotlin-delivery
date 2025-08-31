package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.app.UiText

data class ValidationResult(
    val successful: Boolean,
    val errorMessage: UiText? = null
)


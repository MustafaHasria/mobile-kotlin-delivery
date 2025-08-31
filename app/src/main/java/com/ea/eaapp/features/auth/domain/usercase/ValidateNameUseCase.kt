package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import javax.inject.Inject

class ValidateNameUseCase @Inject constructor() : BaseUseCase<String, ValidationResult> {
    override suspend fun execute(input: String): ValidationResult {
        if (input.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strTheNameCanNotBeBlank)
            )
        }
        return ValidationResult(
            successful = true
        )
    }
}
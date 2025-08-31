package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.functions.isPasswordValid
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import javax.inject.Inject

class ValidatePasswordUseCase @Inject constructor() : BaseUseCase<String, ValidationResult> {
    override suspend fun execute(input: String): ValidationResult {
        if (input.length < 8) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThePasswordNeedsToConsistOfAtLeastEightCharacters),
            )
        }

        if (!isPasswordValid(input)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThePasswordNeedsToContainAtLeastOneLetterAndDigit),
            )
        }
        return ValidationResult(
            successful = true
        )
    }
}
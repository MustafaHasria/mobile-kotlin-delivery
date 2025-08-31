package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.ConfirmPassword
import javax.inject.Inject

class ValidateConfirmPasswordUseCase @Inject constructor() :
    BaseUseCase<ConfirmPassword, ValidationResult> {
    override suspend fun execute(input: ConfirmPassword): ValidationResult {
        if (input.password != input.repeatPassword) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strThePasswordsDoNotMatch)
            )
        }
        return ValidationResult(
            successful = true
        )
    }
}
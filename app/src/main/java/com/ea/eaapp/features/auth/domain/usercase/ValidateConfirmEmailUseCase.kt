package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.ConfirmEmail
import javax.inject.Inject

class ValidateConfirmEmailUseCase @Inject constructor() :
    BaseUseCase<ConfirmEmail, ValidationResult> {
    override suspend fun execute(input: ConfirmEmail): ValidationResult {
        if (input.email != input.repeatEmail) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(resId = R.string.strTheEmailsDoNotMatch)
            )
        }
        return ValidationResult(
            successful = true
        )
    }
}
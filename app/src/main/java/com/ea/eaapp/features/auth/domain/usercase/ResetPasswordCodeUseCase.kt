package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.ResetPassword
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ResetPasswordCodeUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<ResetPassword, Flow<DataState<Unit>>> {

    override suspend fun execute(input: ResetPassword): Flow<DataState<Unit>> {
        return userRepository.resetPassword(input)
    }
}
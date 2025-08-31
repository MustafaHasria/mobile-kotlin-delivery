package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ForgetPasswordCodeUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<String, Flow<DataState<Unit>>> {

    override suspend fun execute(input: String): Flow<DataState<Unit>> {
        return userRepository.validateEmail(input)
    }
}
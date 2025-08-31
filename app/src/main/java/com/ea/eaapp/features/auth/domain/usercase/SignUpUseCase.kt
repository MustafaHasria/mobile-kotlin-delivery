package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.Register
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<Register, Flow<DataState<Unit>>> {

    override suspend fun execute(input: Register): Flow<DataState<Unit>> {
        return userRepository.register(input)
    }
}
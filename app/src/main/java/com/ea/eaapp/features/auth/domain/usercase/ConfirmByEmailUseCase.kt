package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.ConfirmByEmail
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ConfirmByEmailUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<ConfirmByEmail, Flow<DataState<User>>> {

    override suspend fun execute(input: ConfirmByEmail): Flow<DataState<User>> {
        return userRepository.confirmEmail(input)
    }
}
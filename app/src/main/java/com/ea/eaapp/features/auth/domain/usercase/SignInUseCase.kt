package com.ea.eaapp.features.auth.domain.usercase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.auth.domain.model.Login
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val userRepository: AuthRepository
) : BaseUseCase<Login, Flow<DataState<User>>> {

    override suspend fun execute(input: Login): Flow<DataState<User>> {
        return userRepository.login(input)
    }
}
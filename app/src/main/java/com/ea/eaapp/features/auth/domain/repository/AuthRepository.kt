package com.ea.eaapp.features.auth.domain.repository

import com.ea.eaapp.features.auth.domain.model.*
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(domain: Login): Flow<DataState<User>>

    suspend fun register(domain: Register): Flow<DataState<Unit>>

    suspend fun confirmEmail(domain: ConfirmByEmail): Flow<DataState<User>>

    suspend fun validateEmail(email: String): Flow<DataState<Unit>>

    suspend fun confirmPasswordCode(domain: ConfirmByEmail): Flow<DataState<Unit>>

    suspend fun resetPassword(domain: ResetPassword): Flow<DataState<Unit>>

}
package com.ea.eaapp.features.auth.data.repository

import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.auth.data.data_source.AuthRemoteDataSource
import com.ea.eaapp.features.auth.data.mapper.mapFromDomain
import com.ea.eaapp.features.auth.data.mapper.mapFromModel
import com.ea.eaapp.features.auth.domain.model.*
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val checkInternet: CheckInternet,
) : AuthRepository {
    override suspend fun login(domain: Login): Flow<DataState<User>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = authRemoteDataSource.login(
                    model = domain.mapFromDomain()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel()))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
        }
    }

    override suspend fun register(domain: Register): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = authRemoteDataSource.register(
                    model = domain.mapFromDomain()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(Unit))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun confirmEmail(domain: ConfirmByEmail): Flow<DataState<User>> =
        flow {
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = authRemoteDataSource.confirmEmail(
                        model = domain.mapFromDomain()
                    )
                    if (response.status == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel()))
                    } else {
                        emit(DataState.Failure(message = response.message))
                    }
                } catch (exception: Exception) {
                    emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
                }
            } else {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
            }
        }

    override suspend fun validateEmail(email: String): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = authRemoteDataSource.validateEmail(
                    email = email
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(Unit))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun confirmPasswordCode(domain: ConfirmByEmail): Flow<DataState<Unit>> =
        flow {
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response =
                        authRemoteDataSource.confirmPasswordCode(
                            model = domain.mapFromDomain()
                        )
                    if (response.status == Constants.SUCCESS) {
                        emit(DataState.Success(Unit))
                    } else {
                        emit(DataState.Failure(message = response.message))
                    }
                } catch (exception: Exception) {
                    emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
                }
            } else {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
            }
        }

    override suspend fun resetPassword(domain: ResetPassword): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = authRemoteDataSource.resetPassword(
                    model = domain.mapFromDomain()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(Unit))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }
}

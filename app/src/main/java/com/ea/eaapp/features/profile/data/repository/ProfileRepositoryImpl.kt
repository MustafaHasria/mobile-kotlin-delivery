package com.ea.eaapp.features.profile.data.repository

import android.util.Log
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.data.data_source.ProfileRemoteDataSource
import com.ea.eaapp.features.profile.data.mapper.*
import com.ea.eaapp.features.profile.domain.model.*
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MultipartBody
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val profileRemoteDataSource: ProfileRemoteDataSource,
    private val checkInternet: CheckInternet,
) : ProfileRepository {
    val lat1 = 32.56234875
    val lon1 = 30.56234875

    override suspend fun getCustomerProfile(): Flow<DataState<Profile>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getCustomerProfile(
                    token = AppPreferences.getCurrentToken()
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

    override suspend fun updateProfile(domain: UpdateProfile): Flow<DataState<Profile>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.updateProfile(
                    token = AppPreferences.getCurrentToken(),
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

    override suspend fun updateProfilePhoto(file: MultipartBody.Part): Flow<DataState<Unit>> =
        flow {
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.updateProfilePhoto(
                        token = AppPreferences.getCurrentToken(),
                        file = file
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

    override suspend fun updateEmail(domain: UpdateEmail): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.updateEmail(
                    token = AppPreferences.getCurrentToken(),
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

    override suspend fun updatePassword(domain: UpdatePassword): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.updatePassword(
                    token = AppPreferences.getCurrentToken(),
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

    override suspend fun getAppTerms(role: Int, appType: Int): Flow<DataState<List<Term>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getAppTerms(
                    role = role,
                    appType = appType
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel()))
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

    override suspend fun getPolicies(role: Int, appType: Int): Flow<DataState<List<Policy>>> =
        flow {
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.getPolicies(
                        role = role,
                        appType = appType
                    )
                    if (response.status == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromListModel1()))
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

    override suspend fun getFAQs(): Flow<DataState<List<Question>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getFAQs()
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel2()))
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

    override suspend fun getQuestions(): Flow<DataState<List<Question>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getQuestions(
                    token = AppPreferences.getCurrentToken()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel2()))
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

    override suspend fun addQuestion(domain: AddQuestion): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.addQuestion(
                    token = AppPreferences.getCurrentToken(),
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

    override suspend fun getUserComplaints(): Flow<DataState<List<Complaint>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getUserComplaints(
                    token = AppPreferences.getCurrentToken()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel3()))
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

    override suspend fun getComplaintDetails(complaintId: String): Flow<DataState<ComplaintDetails>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getComplaintDetails(
                    token = AppPreferences.getCurrentToken(),
                    complaintId = complaintId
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

    override suspend fun getDeliveryBalanceTransaction(): Flow<DataState<BalanceProcess>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getDeliveryBalanceTransaction(
                    token = AppPreferences.getCurrentToken(),
                    userLat = lat1,
                    userLon = lon1
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromModel()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                Log.d("Tag",exception.message.toString())
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getUserLoyaltyPointsTransactions(): Flow<DataState<LoyaltyPoint>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.getUserLoyaltyPointsTransactions(
                    token = AppPreferences.getCurrentToken(),
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromModel11()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {

                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

}
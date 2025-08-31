package com.ea.eaapp.features.profile.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.*
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

// Step 05
interface ProfileRepository {
    suspend fun getCustomerProfile(): Flow<DataState<Profile>>

    suspend fun updateProfile(domain: UpdateProfile): Flow<DataState<Profile>>

    suspend fun updateProfilePhoto(file: MultipartBody.Part): Flow<DataState<Unit>>

    suspend fun updateEmail(domain: UpdateEmail): Flow<DataState<Unit>>

    suspend fun updatePassword(domain: UpdatePassword): Flow<DataState<Unit>>

    suspend fun getAppTerms(role: Int, appType: Int): Flow<DataState<List<Term>>>

    suspend fun getPolicies(role: Int, appType: Int): Flow<DataState<List<Policy>>>

    suspend fun getFAQs(): Flow<DataState<List<Question>>>

    suspend fun getQuestions(): Flow<DataState<List<Question>>>

    suspend fun addQuestion(domain: AddQuestion): Flow<DataState<Unit>>

    suspend fun getUserComplaints(): Flow<DataState<List<Complaint>>>

    suspend fun getComplaintDetails(complaintId: String): Flow<DataState<ComplaintDetails>>

    suspend fun getDeliveryBalanceTransaction(): Flow<DataState<BalanceProcess>>

    suspend fun getUserLoyaltyPointsTransactions(): Flow<DataState<LoyaltyPoint>>


}
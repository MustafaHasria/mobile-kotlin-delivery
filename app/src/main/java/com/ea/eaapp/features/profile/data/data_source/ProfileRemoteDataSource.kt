package com.ea.eaapp.features.profile.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.profile.data.request.AddQuestionRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateEmailRequestDto
import com.ea.eaapp.features.profile.data.request.UpdatePasswordRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateProfileRequestDto
import com.ea.eaapp.features.profile.data.response.*
import okhttp3.MultipartBody

// Step 03
interface ProfileRemoteDataSource {
    suspend fun getCustomerProfile(token: String): ResponseDto<ProfileResponseDto>
    suspend fun updateProfile(
        token: String,
        model: UpdateProfileRequestDto
    ): ResponseDto<ProfileResponseDto>

    suspend fun updateProfilePhoto(
        token: String,
        file: MultipartBody.Part
    ): ResponseDto<Unit>

    suspend fun updateEmail(
        token: String,
        model: UpdateEmailRequestDto
    ): ResponseDto<Unit>

    suspend fun updatePassword(
        token: String,
        model: UpdatePasswordRequestDto
    ): ResponseDto<Unit>

    suspend fun getAppTerms(
        role: Int,
        appType: Int
    ): ResponseDto<List<TermResponseDto>>

    suspend fun getPolicies(
        role: Int,
        appType: Int
    ): ResponseDto<List<PolicyResponseDto>>

    suspend fun getFAQs(): ResponseDto<List<QuestionResponseDto>>

    suspend fun getQuestions(
        token: String
    ): ResponseDto<List<QuestionResponseDto>>

    suspend fun addQuestion(
        token: String,
        model: AddQuestionRequestDto
    ): ResponseDto<Unit>

    suspend fun getUserComplaints(
        token: String
    ): ResponseDto<List<ComplaintResponseDto>>

    suspend fun getComplaintDetails(
        token: String,
        complaintId: String
    ): ResponseDto<ComplaintDetailsResponseDto>

    suspend fun getDeliveryBalanceTransaction(
        userLat: Double,
        userLon: Double,
        token: String,
    ): ResponseDto<BalanceProcessResponseDto>

    suspend fun getUserLoyaltyPointsTransactions(
        token: String,
    ): ResponseDto<LoyaltyPointResponseDto>
}

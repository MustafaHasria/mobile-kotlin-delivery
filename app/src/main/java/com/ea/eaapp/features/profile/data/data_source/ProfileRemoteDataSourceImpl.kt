package com.ea.eaapp.features.profile.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.profile.data.request.AddQuestionRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateEmailRequestDto
import com.ea.eaapp.features.profile.data.request.UpdatePasswordRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateProfileRequestDto
import com.ea.eaapp.features.profile.data.response.*
import okhttp3.MultipartBody
import javax.inject.Inject

// Step 04
class ProfileRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : ProfileRemoteDataSource {

    override suspend fun getCustomerProfile(
        token: String
    ): ResponseDto<ProfileResponseDto> {
        return api.getCustomerProfile(token = token)
    }

    override suspend fun updateProfile(
        token: String,
        model: UpdateProfileRequestDto
    ): ResponseDto<ProfileResponseDto> {
        return api.updateProfile(token = token, model = model)
    }

    override suspend fun updateProfilePhoto(
        token: String,
        file: MultipartBody.Part
    ): ResponseDto<Unit> {
        return api.updateProfilePhoto(token = token, file = file)
    }

    override suspend fun updateEmail(
        token: String,
        model: UpdateEmailRequestDto
    ): ResponseDto<Unit> {
        return api.updateEmail(token = token, model = model)
    }

    override suspend fun updatePassword(
        token: String,
        model: UpdatePasswordRequestDto
    ): ResponseDto<Unit> {
        return api.updatePassword(token = token, model = model)
    }

    override suspend fun getAppTerms(
        role: Int,
        appType: Int
    ): ResponseDto<List<TermResponseDto>> {
        return api.getAppTerms(role = role, appType = appType)
    }

    override suspend fun getPolicies(
        role: Int,
        appType: Int
    ): ResponseDto<List<PolicyResponseDto>> {
        return api.getPolicies(role = role, appType = appType)
    }

    override suspend fun getFAQs(): ResponseDto<List<QuestionResponseDto>> {
        return api.getFAQS()
    }

    override suspend fun getQuestions(
        token: String
    ): ResponseDto<List<QuestionResponseDto>> {
        return api.getUserQuestions(token = token)
    }

    override suspend fun addQuestion(
        token: String,
        model: AddQuestionRequestDto
    ): ResponseDto<Unit> {
        return api.addUserQuestion(token = token, model = model)
    }

    override suspend fun getUserComplaints(
        token: String
    ): ResponseDto<List<ComplaintResponseDto>> {
        return api.getUserComplaints(token)
    }

    override suspend fun getComplaintDetails(
        token: String,
        complaintId: String
    ): ResponseDto<ComplaintDetailsResponseDto> {
        return api.getComplaintDetails(token, complaintId)
    }

    override suspend fun getDeliveryBalanceTransaction(
        userLat: Double,
        userLon: Double,
        token: String,
    ): ResponseDto<BalanceProcessResponseDto> {
        return api.getDeliveryBalanceTransactions(
            token = token,
            userLat = userLat,
            userLon = userLon,
        )
    }

    override suspend fun getUserLoyaltyPointsTransactions(
        token: String
    ): ResponseDto<LoyaltyPointResponseDto> {
        return api.getUserLoyaltyPointsTransactions(
            token = token
        )
    }

}
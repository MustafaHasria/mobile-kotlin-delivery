package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.ComplaintDetails
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetComplaintDetailsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<String, Flow<DataState<ComplaintDetails>>> {

    override suspend fun execute(input: String): Flow<DataState<ComplaintDetails>> {
        return profileRepository.getComplaintDetails(input)
    }
}
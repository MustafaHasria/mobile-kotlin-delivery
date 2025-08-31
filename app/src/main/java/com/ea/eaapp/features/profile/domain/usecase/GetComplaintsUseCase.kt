package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Complaint
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetComplaintsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Flow<DataState<List<Complaint>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<Complaint>>> {
        return profileRepository.getUserComplaints()
    }
}
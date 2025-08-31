package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Profile
import com.ea.eaapp.features.profile.domain.model.UpdateProfile
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<UpdateProfile, Flow<DataState<Profile>>> {

    override suspend fun execute(input: UpdateProfile): Flow<DataState<Profile>> {
        return profileRepository.updateProfile(input)
    }
}
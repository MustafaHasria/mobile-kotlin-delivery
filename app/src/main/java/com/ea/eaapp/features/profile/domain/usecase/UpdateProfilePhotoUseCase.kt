package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody
import javax.inject.Inject

class UpdateProfilePhotoUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<MultipartBody.Part, Flow<DataState<Unit>>> {

    override suspend fun execute(input: MultipartBody.Part): Flow<DataState<Unit>> {
        return profileRepository.updateProfilePhoto(
            file = input
        )
    }
}
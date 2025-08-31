package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.UpdatePassword
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdatePasswordUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<UpdatePassword, Flow<DataState<Unit>>> {

    override suspend fun execute(input: UpdatePassword): Flow<DataState<Unit>> {
        return profileRepository.updatePassword(input)
    }
}
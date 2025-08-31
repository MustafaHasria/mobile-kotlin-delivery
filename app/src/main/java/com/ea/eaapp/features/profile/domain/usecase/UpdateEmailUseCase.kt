package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.UpdateEmail
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateEmailUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<UpdateEmail, Flow<DataState<Unit>>> {

    override suspend fun execute(input: UpdateEmail): Flow<DataState<Unit>> {
        return profileRepository.updateEmail(input)
    }
}
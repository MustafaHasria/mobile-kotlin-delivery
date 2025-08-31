package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.AddQuestion
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Step 07
class AddQuestionUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<AddQuestion, Flow<DataState<Unit>>> {

    override suspend fun execute(input: AddQuestion): Flow<DataState<Unit>> {
        return profileRepository.addQuestion(domain = input)
    }
}
package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Question
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Step 07
class GetQuestionsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Flow<DataState<List<Question>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<Question>>> {
        return profileRepository.getQuestions()
    }
}
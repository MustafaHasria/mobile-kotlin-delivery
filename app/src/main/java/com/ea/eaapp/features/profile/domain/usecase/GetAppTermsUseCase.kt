package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Term
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAppTermsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Flow<DataState<List<Term>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<Term>>> {
        return profileRepository.getAppTerms(
            role = Constants.USER_ROLE_CUSTOMER,
            appType = Constants.APP_TYPE_ECOMMERCE
        )
    }
}
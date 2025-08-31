package com.ea.eaapp.features.profile.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.LoyaltyPoint
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLoyaltyPointUseCase @Inject constructor(
    private val repository: ProfileRepository
): BaseUseCase<Unit , Flow<DataState<LoyaltyPoint>>> {
    override suspend fun execute(input: Unit): Flow<DataState<LoyaltyPoint>> {
        return repository.getUserLoyaltyPointsTransactions()
    }
}
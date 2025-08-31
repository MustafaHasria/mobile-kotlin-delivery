package com.ea.eaapp.features.combo.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.combo.domain.model.ComboOffer
import com.ea.eaapp.features.combo.domain.repository.ComboRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCombOfferByIdUseCase @Inject constructor(
    val repository: ComboRepository
): BaseUseCase<String, Flow<DataState<ComboOffer>>>{
    override suspend fun execute(input: String): Flow<DataState<ComboOffer>> {
        return repository.getComboOfferById(input)
    }
}
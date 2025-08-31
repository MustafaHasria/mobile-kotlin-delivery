package com.ea.eaapp.features.combo.domain.repository

import com.ea.eaapp.features.combo.domain.model.ComboOffer
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow

interface ComboRepository {
    suspend fun getComboOfferById(comboId: String): Flow<DataState<ComboOffer>>

}
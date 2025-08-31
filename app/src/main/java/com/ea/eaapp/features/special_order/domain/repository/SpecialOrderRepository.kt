package com.ea.eaapp.features.special_order.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.special_order.domain.model.AddSpecialOrder
import kotlinx.coroutines.flow.Flow

interface SpecialOrderRepository {

    suspend fun addSpecialOrder(addSpecialOrder: AddSpecialOrder): Flow<DataState<String>>

}
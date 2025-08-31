package com.ea.eaapp.features.meal.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.AddOrder
import com.ea.eaapp.features.meal.domain.model.Product
import com.ea.eaapp.features.meal.domain.model.ProductInfo
import kotlinx.coroutines.flow.Flow

interface MealRepository {
    suspend fun getProductDetails(productId: String): Flow<DataState<Product>>

    suspend fun addOrder(domain: AddOrder): Flow<DataState<String>>
    suspend fun getProductInfo(ids: List<String>): Flow<DataState<List<ProductInfo>>>
}
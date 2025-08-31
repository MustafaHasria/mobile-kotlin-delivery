package com.ea.eaapp.features.home.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.home.domain.model.Ads
import com.ea.eaapp.features.home.domain.model.LiveVideo
import kotlinx.coroutines.flow.Flow

interface HomeRepository {

    suspend fun getAds(): Flow<DataState<List<Ads>>>
    suspend fun getLiveVideos(): Flow<DataState<List<LiveVideo>>>

}
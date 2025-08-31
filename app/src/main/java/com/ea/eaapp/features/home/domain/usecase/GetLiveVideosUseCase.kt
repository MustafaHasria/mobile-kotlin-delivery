package com.ea.eaapp.features.home.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.home.domain.model.LiveVideo
import com.ea.eaapp.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

//class GetLiveVideosUseCase @Inject constructor(
//    private val homeRepository: HomeRepository
//): BaseUseCase<Unit, Flow<DataState<List<LiveVideo>>>> {
//    override suspend fun execute(input: Unit): Flow<DataState<List<LiveVideo>>> {
//        return homeRepository.getLiveVideos()
//    }
//}
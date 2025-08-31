package com.ea.eaapp.features.order.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.QRCodeRequest
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserQrCodeUseCase @Inject constructor(
    private val repository: OrderRepository,
):BaseUseCase<QRCodeRequest,Flow<DataState<String>>> {
    override suspend fun execute(input: QRCodeRequest): Flow<DataState<String>> {
        return repository.getOrderQRCode(input)
    }
}
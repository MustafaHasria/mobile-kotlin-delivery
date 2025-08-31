package com.ea.eaapp.features.payment.data.repository

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.features.payment.domain.repository.PaymentRepository
import javax.inject.Inject

class PaymentRepositoryImpl @Inject constructor(
    val api: EAApi
) : PaymentRepository
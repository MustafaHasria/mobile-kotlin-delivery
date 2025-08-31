package com.ea.eaapp.core.generic.usecase

interface BaseUseCase<In, Out>{
    suspend fun execute(input: In): Out
}
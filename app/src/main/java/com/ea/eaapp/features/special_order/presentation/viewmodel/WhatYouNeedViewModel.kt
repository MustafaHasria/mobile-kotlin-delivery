package com.ea.eaapp.features.special_order.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class WhatYouNeedViewModel @Inject constructor(

) : ViewModel() {
    val toggleButton = mutableStateOf(0)

    val cach = mutableStateOf(false)
    val electronicPayment = mutableStateOf(false)
    val isCheck = mutableStateOf(false)
}
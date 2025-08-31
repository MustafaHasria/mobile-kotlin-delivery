package com.ea.eaapp.features.payment.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel @Inject constructor(
) : ViewModel() {

    val cach = mutableStateOf(false)
    val electronicPayment = mutableStateOf(false)
    val isUseInOrder = mutableStateOf(false)
    val isSaveForNextPayment = mutableStateOf(false)

    // change of display way for restaurants card
    val displayWay = mutableStateOf(0)

    val names = MutableLiveData<String>()

}
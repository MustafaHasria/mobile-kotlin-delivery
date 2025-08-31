package com.ea.eaapp.features.profile.domain.model


data class LoyaltyPoint(
    val points: Int,
    val loyalityProcessForUser: List<LoyaltyPointProcess>
)

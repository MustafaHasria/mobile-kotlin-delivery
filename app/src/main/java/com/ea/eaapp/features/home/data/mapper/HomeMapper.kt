package com.ea.eaapp.features.home.data.mapper

import com.ea.eaapp.features.home.data.response.AdsResponseDto
import com.ea.eaapp.features.home.domain.model.Ads

//region Ads

fun AdsResponseDto.mapFromModel() = Ads(
    id = this.id,
    name = this.name,
    image = this.image
)

fun Ads.mapFromDomain() = AdsResponseDto(
    id = this.id,
    name = this.name,
    image = this.image
)

fun List<AdsResponseDto>.mapFromListModel(): List<Ads> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Ads>.mapFromListDomain(): List<AdsResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion
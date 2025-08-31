package com.ea.eaapp.features.combo.domain.model

data class ComboCategory(
    val categoryName : String,
    val products : List<ComboProduct>
)
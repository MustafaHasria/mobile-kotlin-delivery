package com.ea.eaapp.core.component

import androidx.compose.runtime.Composable

@Composable
fun VisibilityItem(
    item: @Composable () -> Unit = {},
    state: Boolean
) {
    if (state) {
        item()
    }
}
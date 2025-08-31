package com.ea.eaapp.features.auth.presentation.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppText

@Composable
fun TextWelcome(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.subtitle2,
        fontSize = AppText.dim24,
        color = MaterialTheme.colors.primary,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Start,
        modifier = Modifier
            .padding(horizontal = AppMargin.dim16)
    )
}
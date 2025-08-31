package com.ea.eaapp.features.profile.presentation.component.item

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun TermsOfUseDescription() {
    Text(
        text = stringResource(id = R.string.strTermsOfUseDescription),
        color = MaterialTheme.colors.onBackground,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        style = MaterialTheme.typography.subtitle2,
        lineHeight = 25.sp
    )
}

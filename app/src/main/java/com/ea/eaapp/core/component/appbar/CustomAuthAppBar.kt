package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.ea.eaapp.R
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

/*
* App bar auth screens
* isSkip flag use to visible and un visible skip button
*/
@Composable
fun CustomAuthAppBar(
    backOnClick: () -> Unit,
    skipOnClick: () -> Unit,
    isSkip: Boolean,
    isBack: Boolean = true,
    title: String = ""
) {
    Card(
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.secondary,
        shape = RoundedCornerShape(
            bottomEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner16
        )
    ) {
        Row(
            Modifier
                .padding(AppMargin.dim16)
                .fillMaxWidth()
                .statusBarsPadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (isBack) {
                IconButton(
                    modifier = Modifier.size(AppSize.size25),
                    onClick = { backOnClick() }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_back),
                        contentDescription = "Back",
                        tint = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .routate(isBackButton = true)
                            .size(AppSize.size15)
                    )
                }
            }

            Text(
                text = title,
                modifier = Modifier.weight(1.0f),
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onBackground,
                textAlign = TextAlign.Center
            )

            if (isSkip) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                        .clickable { skipOnClick() }
                ) {
                    Text(
                        text = stringResource(id = R.string.strSkip),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .padding(horizontal = AppMargin.dim4)
                    )
                }
            }
        }
    }
}
package com.ea.eaapp.features.order.presentation.composable.item

import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.payment.presentation.composable.style.textStyleChoosePaymentValuesName
import com.ea.eaapp.features.payment.presentation.composable.style.textStyleChoosePaymentValuesPlaceholder
import com.ea.eaapp.features.payment.presentation.composable.style.textStyleChoosePaymentValuesPrice

@Composable
fun CaptionWithPriceItem(
    name: String,
    price: String,
    placeholder: String = "",
    withIcon: Boolean = false,
    withPlaceholder: Boolean = false
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            color = MaterialTheme.colors.onBackground,
            style = MaterialTheme.typography.body1,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        if (withIcon) {
            Row {
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Icon(
                    painter = painterResource(id = R.drawable.ic_info),
                    contentDescription = "Info",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size15)
                )
            }
        }

        if (withPlaceholder) {
            Row {
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = placeholder,
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.body2,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.weight(1.0f))

        Text(
            text = price,
            color = if (name == stringResource(id = R.string.strTotal))
            MaterialTheme.colors.primary
            else
                MaterialTheme.colors.onBackground,
            style = if (name == stringResource(id = R.string.strTotal))
                MaterialTheme.typography.subtitle1
            else
                MaterialTheme.typography.body1,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

}


package com.ea.eaapp.core.component.button.toggle

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CustomToggleButton(
    state: Int,
    onClickCard: () -> Unit,
    onClickList: () -> Unit,
    modifier: Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Card(
            modifier = Modifier
                .wrapContentSize()
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    onClickCard()
                },
            shape = RoundedCornerShape(AppCornerShape.corner4),
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(AppMargin.dim6)
            ) {
                Icon(
                    painter = if (state == 0)
                        painterResource(id = R.drawable.ic_card_check)
                    else
                        painterResource(id = R.drawable.ic_card_uncheck),
                    contentDescription = "",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size20)
                )
                AnimatedVisibility(
                    visible = state == 1
                ) {
                    Row {
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = stringResource(id = R.string.strCard),
                            style = MaterialTheme.typography.body1
                        )
                    }

                }
            }
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        Card(
            modifier = Modifier
                .wrapContentSize()
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    onClickList()
                },
            shape = RoundedCornerShape(AppCornerShape.corner4),
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(AppMargin.dim6)
            ) {
                Icon(
                    painter = if (state == 1)
                        painterResource(id = R.drawable.ic_list_check)
                    else
                        painterResource(id = R.drawable.ic_list_uncheck),
                    contentDescription = "",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size20)
                )
                AnimatedVisibility(
                    visible = state == 0
                ) {
                    Row {
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = stringResource(id = R.string.strList),
                            style = MaterialTheme.typography.body1,
                            color = MaterialTheme.colors.onBackground
                        )
                    }
                }
            }
        }
    }
}


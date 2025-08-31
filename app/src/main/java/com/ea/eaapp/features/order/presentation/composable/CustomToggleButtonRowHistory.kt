package com.ea.eaapp.features.order.presentation.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver

@Composable
fun CustomToggleButtonRowHistory(
    state: Int,
    padding: Dp = AppMargin.dim16,
    onClickOne: () -> Unit,
    onClickTwo: () -> Unit,
    onClickThree: () -> Unit,
    onClickFour: () -> Unit,
    textOne: String,
    textTwo: String,
    textThree: String,
    textFour: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colors.background
            )
            .height(AppSize.size48)
    ) {


        Column(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    MaterialTheme.colors.background
                )
                .clickable {
                    onClickOne()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.weight(1.0f),
                contentAlignment = Alignment.Center
            ) {


                Text(
                    text = textOne,
                    style = MaterialTheme.typography.subtitle2,
                    color = if (state == 0)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Divider(
                modifier = Modifier
                    .fillMaxWidth(),
                color = if (state == 0)
                    MaterialTheme.colors.primary
                else
                    colorSilver,
            )
        }

        Column(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color =
                    MaterialTheme.colors.background
                )
                .clickable {
                    onClickTwo()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.weight(1.0f),
                contentAlignment = Alignment.Center
            ) {


                Text(
                    text = textTwo,
                    style = MaterialTheme.typography.subtitle2,
                    color = if (state == 1)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Divider(
                modifier = Modifier
                    .fillMaxWidth(),
                color = if (state == 1)
                    MaterialTheme.colors.primary
                else
                    colorSilver,
            )
        }
        Column(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color =
                    MaterialTheme.colors.background
                )
                .clickable {
                    onClickThree()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.weight(1.0f),
                contentAlignment = Alignment.Center
            ) {


                Text(
                    text = textThree,
                    style = MaterialTheme.typography.subtitle2,
                    color = if (state == 2)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Divider(
                modifier = Modifier
                    .fillMaxWidth(),
                color = if (state == 2)
                    MaterialTheme.colors.primary
                else
                    colorSilver,
            )
        }
        Column(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color =
                    MaterialTheme.colors.background
                )
                .clickable {
                    onClickFour()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.weight(1.0f),
                contentAlignment = Alignment.Center
            ) {


                Text(
                    text = textFour,
                    style = MaterialTheme.typography.subtitle2,
                    color = if (state == 3)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Divider(
                modifier = Modifier
                    .fillMaxWidth(),
                color = if (state == 3)
                    MaterialTheme.colors.primary
                else
                    colorSilver,
            )
        }
    }

}




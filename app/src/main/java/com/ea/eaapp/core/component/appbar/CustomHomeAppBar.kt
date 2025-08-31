package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.component.image.CustomCircleImage
import com.ea.eaapp.core.component.textfield.CustomTextFieldSearch
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.colorSilver

/*
* App bar home screen
*/
@Composable
fun CustomHomeAppBar(
    notificationOnClick: () -> Unit,
    changeOnClick: () -> Unit,
    profileOnClick: () -> Unit,
    userName: String? = null,
    userImage: String? = null,
    message: String,
    searchText: String,
    onValueChange:(String) -> Unit,
    onSearch: () -> Unit
) {
    val firstText = "$message ${userName.orEmpty()}"
    val secondText = stringResource(id = R.string.strDeliveryTo) + " Aleppo"
    Card(
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.secondary,
        shape = RoundedCornerShape(
            bottomEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner16
        )
    ) {
        Column {
            Row(
                Modifier
                    .padding(
                        start = AppMargin.dim16,
                        end = AppMargin.dim16,
                        top = AppMargin.dim8,
                        bottom = AppMargin.dim16,
                    )
                    .statusBarsPadding(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {

                // User Image
                CustomCircleImage(
                    url = userImage,
                    onClick = profileOnClick,
                    placeHolder = R.drawable.img_male_place_holder
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                // User Info
                Column(modifier = Modifier.weight(1.0f)) {
                    Text(
                        text = firstText,
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis
                    )
                    Row {
                        Text(
                            text = secondText,
                            style = MaterialTheme.typography.body1,
                            color = colorSilver
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        Text(
                            text = stringResource(id = R.string.strChange),
                            style = MaterialTheme.typography.body1,
                            color = MaterialTheme.colors.primary,
                            modifier = Modifier
                                .clip(RoundedCornerShape(AppCornerShape.corner8))
                                .clickable {
                                    changeOnClick()
                                },
                            textDecoration = TextDecoration.Underline
                        )
                    }
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                // Notification Button
                CustomCircleButton(
                    painter = painterResource(id = R.drawable.ic_notification),
                    iconColor = MaterialTheme.colors.onBackground,
                    onClick = {
                        notificationOnClick()
                    },
                    withBorder = 1
                )
            }

            Row(
                modifier = Modifier.padding(
                    start = AppMargin.dim16,
                    end = AppMargin.dim16,
                    bottom = AppMargin.dim16,
                )
            ) {
                CustomTextFieldSearch(
                    text = searchText,
                    onValueChange = onValueChange,
                    onSearch = onSearch
                )
            }

        }
    }
}
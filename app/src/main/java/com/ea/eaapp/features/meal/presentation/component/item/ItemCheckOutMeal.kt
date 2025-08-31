package com.ea.eaapp.features.meal.presentation.component.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.meal.presentation.view.dialog.DeleteItemCheckOutMealDialog

@Composable
fun ItemCheckOutMeal(url: String) {
    val showDialog = remember { mutableStateOf(false) }

    if (showDialog.value) {
        DeleteItemCheckOutMealDialog(
            setShowDialog = { showDialog.value = it }) {
        }
    }

    Card(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            ),
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(
            topStart = AppCornerShape.corner8,
            topEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner8,
            bottomEnd = AppCornerShape.corner16,
        ),
    ) {
        Row {
            Box(
                modifier = Modifier
                    .size(AppSize.size100)
                    .background(
                        shape = RoundedCornerShape(
                            topStart = AppCornerShape.corner8,
                            topEnd = AppCornerShape.corner8,
                            bottomStart = AppCornerShape.corner8,
                            bottomEnd = AppCornerShape.corner8,
                        ),
                        color = colorBlack
                    )
            ) {
                AsyncImage(
                    model = "https://images.pexels.com/photos/376464/pexels-photo-376464.jpeg?cs=srgb&dl=pexels-ash-376464.jpg&fm=jpg",
                    contentScale = ContentScale.Crop,
                    contentDescription = "",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                )
            }

            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.fillMaxHeight()
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = AppMargin.dim12,
                            end = AppMargin.dim12
                        )
                ) {
                    Text(
                        text = "Meal Name",
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.padding(start = AppMargin.dim12)
                    )

                    IconButton(
                        onClick = {
                            showDialog.value = true
                        },
                        modifier = Modifier.size(AppSize.size20)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_delete),
                            contentDescription = "X",
                            tint = MaterialTheme.colors.onBackground,
                            modifier = Modifier
                                .size(AppSize.size20)
                        )
                    }
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim16))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim12)
                ) {
                    Text(
                        text = "$98.00",
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.weight(1.0f))
                    Counter()
                }

            }
        }
    }
}

@Composable
private fun Counter() {
    val count = remember {
        mutableStateOf(1)
    }
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { count.value-- },
            modifier = Modifier
                .background(
                    shape = CircleShape,
                    color = MaterialTheme.colors.primary
                )
                .size(AppSize.size25)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_minus),
                contentDescription = "",
                modifier = Modifier.size(AppSize.size10),
                tint = colorWhite,
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Text(
            text = count.value.toString(),
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier.size(AppSize.size20),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        IconButton(
            onClick = { count.value++ },
            modifier = Modifier
                .background(
                    shape = CircleShape,
                    color = MaterialTheme.colors.primary
                )
                .size(AppSize.size25)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = "",
                modifier = Modifier.size(AppSize.size10),
                tint = colorWhite
            )
        }
    }
}
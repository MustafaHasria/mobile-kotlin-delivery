package com.ea.eaapp.features.util.filter_bottom_sheet.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.util.filter_bottom_sheet.viewmodel.FilterViewModel
import com.google.accompanist.flowlayout.FlowRow
import kotlinx.coroutines.CoroutineScope

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun FilterBottomSheet(
    viewModel: FilterViewModel = hiltViewModel(),
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {

    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(AppMargin.dim50)
                        .height(AppMargin.dim4)
                        .background(color = colorSilver)
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(id = R.string.strFilters),
                    style = MaterialTheme.typography.subtitle1,
                    color = MaterialTheme.colors.onBackground,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "close",
                    tint = MaterialTheme.colors.onBackground,
                    modifier = Modifier
                        .size(AppSize.size20)
                        .graphicsLayer {
                            rotationZ = 45f
                        }
                )

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .background(color = colorSilver)
            )
            //region Category

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(id = R.string.strCategory),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.8f),
                    maxLines = 1
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                        .clickable { }
                ) {
                    Text(
                        text = stringResource(id = R.string.strReset),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.primary,
                        maxLines = 1
                    )
                }
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            FlowRow(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
                viewModel.categories.value.mapIndexed { index, category ->
                    ChipOption(
                        index = index, 0, viewModel
                    )
                }
            }

            //endregion

            //region PopularFilters

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(id = R.string.strPopularFilters),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.8f),
                    maxLines = 1
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                        .clickable { }
                ) {
                    Text(
                        text = stringResource(id = R.string.strReset),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.primary,
                        maxLines = 1
                    )
                }

            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            FlowRow(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
                viewModel.popular.value.mapIndexed { index, category ->
                    ChipOption(
                        index = index, 1, viewModel
                    )
                }
            }

            //endregion

            //region Sort by

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(id = R.string.strSortBy),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.8f),
                    maxLines = 1
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                        .clickable { }
                ) {
                    Text(
                        text = stringResource(id = R.string.strReset),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.primary,
                        maxLines = 1
                    )
                }
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            FlowRow(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
                viewModel.sortBy.value.mapIndexed { index, category ->
                    ChipOption(
                        index = index, 2, viewModel
                    )
                }
            }

            //endregion

            //region Button

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            CustomRectangleButton(
                onClick = { },
                text = stringResource(id = R.string.strApply)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim16))

            //endregion
        }
    }
}

@Composable
private fun ChipOption(index: Int, type: Int, viewModel: FilterViewModel) {
    Box(
        modifier = Modifier
            .wrapContentSize()
            .padding(AppMargin.dim2)
            .background(
                shape = RoundedCornerShape(AppCornerShape.corner4),
                color = when (type) {
                    0 -> {
                        if (viewModel.categories.value[index].isSelected) MaterialTheme.colors.primary else Color(
                            0XFFF5F5F5
                        )
                    }
                    1 -> {
                        if (viewModel.popular.value[index].isSelected) MaterialTheme.colors.primary else Color(
                            0XFFF5F5F5
                        )
                    }
                    else -> {
                        if (viewModel.sortBy.value[index].isSelected) MaterialTheme.colors.primary else Color(
                            0XFFF5F5F5
                        )
                    }
                }
            )
            .clip(RoundedCornerShape(AppCornerShape.corner4))
            .clickable {
                when (type) {
                    0 -> {
                        viewModel.categories.value =
                            viewModel.categories.value.mapIndexed { j, item ->
                                if (index == j) {
                                    item.copy(isSelected = !item.isSelected)
                                } else item
                            }
                    }
                    1 -> {
                        viewModel.popular.value = viewModel.popular.value.mapIndexed { j, item ->
                            if (index == j) {
                                item.copy(isSelected = !item.isSelected)
                            } else item
                        }
                    }
                    2 -> {
                        viewModel.sortBy.value = viewModel.sortBy.value.mapIndexed { j, item ->
                            if (index == j) {
                                item.copy(isSelected = !item.isSelected)
                            } else item
                        }
                    }
                }
            },
    ) {
        Text(
            text = when (type) {
                0 -> {
                    viewModel.categories.value[index].name
                }
                1 -> {
                    viewModel.popular.value[index].name
                }
                else -> {
                    viewModel.sortBy.value[index].name
                }
            },
            color = when (type) {
                0 -> {
                    if (viewModel.categories.value[index].isSelected) colorWhite else colorBlack1.copy(
                        alpha = 0.5f
                    )
                }
                1 -> {
                    if (viewModel.popular.value[index].isSelected) colorWhite else colorBlack1.copy(
                        alpha = 0.5f
                    )
                }
                else -> {
                    if (viewModel.sortBy.value[index].isSelected) colorWhite else colorBlack1.copy(
                        alpha = 0.5f
                    )
                }
            },
            style = MaterialTheme.typography.body1,
            modifier = Modifier.padding(horizontal = AppMargin.dim12, vertical = AppMargin.dim6),
        )
    }
}


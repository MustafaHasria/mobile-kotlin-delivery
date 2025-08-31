package com.ea.eaapp.core.component.expanded

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.ea.eaapp.R
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CustomExpandableCard1(
    title: @Composable () -> Unit,
    isExpand: Boolean = false,
    padding: Dp = AppMargin.dim16,
    withTopDivider: Boolean = true,
    withBottomDivider: Boolean = true,
    body: @Composable () -> Unit = {}
) {
    val isExpanded = remember {
        mutableStateOf(isExpand)
    }
    Column {
        if (withTopDivider) {
            CustomDivider()
        }
        Card(
            backgroundColor = MaterialTheme.colors.background,
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
        ) {
            Column {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.padding(horizontal = padding)
                ) {
                    title()
                    CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
                        IconButton(
                            onClick = { isExpanded.value = !(isExpanded.value) }
                        ) {
                            Icon(
                                painter = if (isExpanded.value) painterResource(id = R.drawable.ic_show_less) else painterResource(
                                    id = R.drawable.ic_show_more
                                ),
                                contentDescription = "Expanded",
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(AppSize.size15)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                if (isExpanded.value) {
                    body()
                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                }
            }
        }
        if (withBottomDivider) {
            CustomDivider()
        }
    }
}
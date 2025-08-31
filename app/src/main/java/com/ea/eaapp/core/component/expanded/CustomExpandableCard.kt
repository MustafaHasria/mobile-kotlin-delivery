package com.ea.eaapp.core.component.expanded

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CustomExpandableCard(
    title: String,
    isExpand: Boolean = false,
    body: @Composable () -> Unit = {}
) {
    val isExpanded = remember {
        mutableStateOf(isExpand)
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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = AppMargin.dim16)
            ) {
                Text(text = title, modifier = Modifier.weight(1.0f))

                IconButton(
                    modifier = Modifier.size(AppSize.size50),
                    onClick = { isExpanded.value = !(isExpanded.value) }
                ) {
                    Icon(
                        painter = if (isExpanded.value) painterResource(id = R.drawable.ic_show_less) else painterResource(
                            id = R.drawable.ic_show_more
                        ),
                        contentDescription = "Expanded",
                        tint = MaterialTheme.colors.primary
                    )
                }
            }
            if (isExpanded.value) {
                body()
            }
        }

    }
}
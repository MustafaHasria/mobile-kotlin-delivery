package com.ea.eaapp.features.profile.presentation.component.item

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.profile.domain.model.Question

@Composable
fun ItemExpandedQuestionCard(
    onClick: () -> Unit = {},
    question: Question
) {
    Card(
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
        ),
        elevation = 0.dp,
        modifier = Modifier
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim8)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .clickable {
                        onClick()
                    }
                    .padding(horizontal = AppMargin.dim16)
                    .padding(vertical = AppMargin.dim12)

            ) {
                Text(
                    text = question.question,
                    modifier = Modifier.weight(1.0f),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = if (question.isExpanded) Int.MAX_VALUE else 1
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Icon(
                    painter = if (question.isExpanded) painterResource(id = R.drawable.ic_show_less) else painterResource(
                        id = R.drawable.ic_show_more
                    ),
                    contentDescription = "Expanded",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size20)
                )
            }

            if (question.isExpanded) {
                Text(
                    text = question.answer,
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                    modifier = Modifier
                        .padding(horizontal = AppMargin.dim16)
                        .padding(bottom = AppMargin.dim16)
                )
            }
        }
    }
}
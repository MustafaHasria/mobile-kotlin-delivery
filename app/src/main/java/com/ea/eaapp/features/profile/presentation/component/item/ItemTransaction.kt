package com.ea.eaapp.features.profile.presentation.component.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.functions.getCurrentDate
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorBlue
import com.ea.eaapp.features.profile.domain.model.LoyaltyPointProcess
import com.ea.eaapp.features.profile.domain.model.Transaction

/*
* 0 -> Use with Icon in BalanceScreen
* 1 -> Use with Code in MyComplaintsScreen
*/
@Composable
fun ItemTransaction(
    type: Int = 1,
    transactions: Transaction,
    navController: NavController
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                modifier = Modifier.padding(AppMargin.dim16),
            ) {
                if (type == 0) {
                    Box(
                        modifier = Modifier
                            .size(AppSize.size35)
                            .background(shape = CircleShape, color = Color(0XFFF5F5F5))
                            .align(Alignment.CenterVertically)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_transaction),
                            contentDescription = "",
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier
                                .size(AppSize.size20)
                                .align(Alignment.Center)
                        )
                    }
                } else if (type == 1) {
                    Text(
                        text = "#123",
                        color = MaterialTheme.colors.primary,
                        style = MaterialTheme.typography.body1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Column(modifier = Modifier.weight(1.0f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (transactions.description != null)transactions.description else "",
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.onSurface,
                            modifier = Modifier.weight(1.0f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = transactions.creationDate.getCurrentDate(),
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (type == 0) {
                            Text(
                                text = "+20 point",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        }
                        Text(
                            text = transactions.amount.toString(),
                            style = MaterialTheme.typography.h2,
                            color = colorBlue,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.padding(1.dp))
    }
}

@Composable
fun ItemTransactionLoyaltyPoint(
    type: Int = 1,
    transactions: LoyaltyPointProcess,
    navController: NavController
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                modifier = Modifier.padding(AppMargin.dim16),
            ) {
                if (type == 0) {
                    Box(
                        modifier = Modifier
                            .size(AppSize.size35)
                            .background(shape = CircleShape, color = Color(0XFFF5F5F5))
                            .align(Alignment.CenterVertically)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_transaction),
                            contentDescription = "",
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier
                                .size(AppSize.size20)
                                .align(Alignment.Center)
                        )
                    }
                } else if (type == 1) {
                    Text(
                        text = "#123",
                        color = MaterialTheme.colors.primary,
                        style = MaterialTheme.typography.body1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Column(modifier = Modifier.weight(1.0f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "transactions.description",
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.onSurface,
                            modifier = Modifier.weight(1.0f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = transactions.creationDate.getCurrentDate(),
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (type == 0) {
                            Text(
                                text = "+20 point",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        }
                        Text(
                            text = transactions.points.toString(),
                            style = MaterialTheme.typography.h2,
                            color = colorBlue,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.padding(1.dp))
    }
}

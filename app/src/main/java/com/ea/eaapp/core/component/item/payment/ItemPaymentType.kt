package com.ea.eaapp.core.component.item.payment

/*
@Composable
fun ItemPaymentType(
    title: String,
    type: Int,
    padding: Dp = AppMargin.dim16,
    onClick: (Int, Boolean) -> Unit
//    viewModel: WhatYouNeedViewModel,
) {
    Card(
        modifier = Modifier.padding(horizontal = padding),
        backgroundColor = MaterialTheme.colors.surface,
        elevation = 0.dp,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {

    }
    Button(
        onClick = {
            if (type == 0) {
                viewModel.cach.value = true
                viewModel.electronicPayment.value = false
            } else {
                viewModel.cach.value = false
                viewModel.electronicPayment.value = true
            }
            onClick(type, true)
        },
        shape = RoundedCornerShape(AppCornerShape.corner8),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = MaterialTheme.colors.surface
        ),
        elevation = ButtonDefaults.elevation(
            defaultElevation = 0.dp
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (type == 0) {
                if (viewModel.cach.value) MaterialTheme.colors.primary else MaterialTheme.colors.primary.copy(
                    alpha = 0.3f
                )
            } else {
                if (viewModel.electronicPayment.value) MaterialTheme.colors.primary else MaterialTheme.colors.primary.copy(
                    alpha = 0.3f
                )
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .height(AppSize.size50)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter =
                if (type == 0) {
                    if (viewModel.cach.value)
                        painterResource(id = R.drawable.ic_check_box)
                    else
                        painterResource(id = R.drawable.ic_un_check_box)
                } else {
                    if (viewModel.electronicPayment.value)
                        painterResource(id = R.drawable.ic_check_box)
                    else
                        painterResource(id = R.drawable.ic_un_check_box)
                },
                contentDescription = "CheckBox",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size25)
            )
            Text(
                text = title,
                color =
                if (type == 0) {
                    if (viewModel.cach.value) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground
                } else {
                    if (viewModel.electronicPayment.value) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim8),
                style = textStyleChoosePaymentItemName,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Start
            )
        }

    }
}
 */
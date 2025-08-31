package com.ea.eaapp.features.payment.presentation.view.dialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CvvDialog(
    setShowDialog: (Boolean) -> Unit,
    returnValue: (Boolean) -> Unit
) {
    Dialog(onDismissRequest = {
//        setShowDialog(false)
    }) {
        Column {
            Card(
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth(),
                elevation = AppElevation.elevation8,
                backgroundColor = MaterialTheme.colors.surface,
                shape = RoundedCornerShape(AppCornerShape.corner8)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(AppMargin.dim12)
                ) {
                }
            }

            Image(
                painter = painterResource(id = R.drawable.bg_polygon),
                contentDescription = "",
                modifier = Modifier.size(AppSize.size50)
            )
        }
    }
}

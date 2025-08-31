package com.ea.eaapp.features.meal.presentation.view.dialog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.window.Dialog
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*

@Composable
fun DeleteItemCheckOutMealDialog(
    setShowDialog: (Boolean) -> Unit,
    returnValue: (Boolean) -> Unit
) {
    Dialog(onDismissRequest = { setShowDialog(false) }) {
        Card(
            modifier = Modifier
                .wrapContentHeight()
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

                IconButton(
                    onClick = { },
                    modifier = Modifier.size(AppSize.size25)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_info),
                        contentDescription = "Info",
                        tint = MaterialTheme.colors.error,
                        modifier = Modifier.size(AppSize.size25)
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Text(
                    text = stringResource(id = R.string.strDeleteItem),
                    modifier = Modifier.fillMaxWidth(),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleDialogDeleteTitle
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Text(
                    text = stringResource(id = R.string.strAreYouSureYouWantToDeleteThisItemFromYourCart),
                    modifier = Modifier.fillMaxWidth(),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    color = colorSilver,
                    style = textStyleDialogDeleteExplain
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                //region Buttons

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            setShowDialog(false)
                        },
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = MaterialTheme.colors.surface
                        ),
                        modifier = Modifier
                            .height(AppSize.size40)
                            .weight(1.0f)
                    ) {
                        Text(
                            text = stringResource(id = R.string.strCancel),
                            style = MaterialTheme.typography.button,
                            color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f)
                        )
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    Button(
                        onClick = {
                            setShowDialog(false)
                        },
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = colorRed
                        ),
                        modifier = Modifier
                            .height(AppSize.size40)
                            .weight(1.0f)
                    ) {
                        Text(
                            text = stringResource(id = R.string.strDelete),
                            style = MaterialTheme.typography.button,
                            color = colorWhite
                        )
                    }

                }

                //endregion
            }
        }

    }
}

@Composable
private fun CustomButton() {


}

val textStyleDialogDeleteTitle = TextStyle(
    fontWeight = FontWeight.W500,
    fontSize = AppText.dim16,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal
)


val textStyleDialogDeleteExplain = TextStyle(
    fontWeight = FontWeight.W400,
    fontSize = AppText.dim13,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal
)
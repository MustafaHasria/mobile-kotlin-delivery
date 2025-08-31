package com.ea.eaapp.features.order.presentation.order_qr_code.view

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemWorkTime
import com.ea.eaapp.core.component.shimmer.ShimmerQRCode
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.presentation.order_qr_code.viewmodel.QRCodeOnEvent
import com.ea.eaapp.features.order.presentation.order_qr_code.viewmodel.QRCodeViewModel
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.WriterException
import com.google.zxing.qrcode.QRCodeWriter
import com.holix.android.bottomsheetdialog.compose.BottomSheetBehaviorProperties
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun QRCodeBottomSheet(
    viewModel: QRCodeViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    orderId: String,
    orderNumber: String
){
    val context = LocalContext.current
    viewModel.onEvent(QRCodeOnEvent.GetQRCode(orderId = orderId, orderNumber = orderNumber))
    BottomSheetDialog(
        onDismissRequest = { setShowBottomSheet(false) },
        properties = BottomSheetDialogProperties(
            dismissWithAnimation = true,
            behaviorProperties = BottomSheetBehaviorProperties(
                skipCollapsed = true,
                halfExpandedRatio = 0.7f,
            )
        )
    ) {
        Content(
            navController = navController,
            viewModel = viewModel,
            setShowBottomSheet = setShowBottomSheet,
            returnValue = returnValue,
            context = context
        )
    }

}


@Composable
private fun Content(
    navController: NavController,
    viewModel: QRCodeViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context
) {


    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = AppCornerShape.corner8,
            topEnd = AppCornerShape.corner8
        )
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            CustomHandDivider()
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Text(
                text = stringResource(id = R.string.strScanQRCode),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colors.primary,
                style = MaterialTheme.typography.subtitle2,
                fontWeight = FontWeight.W600
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomDivider()

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            val qrCodeState = viewModel.qrCodeState.value
            when (qrCodeState) {
                is DataState.Loading -> {
                    repeat(5) {
                        AnimatedShimmer {
                            ShimmerQRCode(brush = it)
                        }
                    }
                }
                is DataState.Success -> {
                    val qrCode = qrCodeState.data
                    imageQRCode(qrCodeState.data,setShowBottomSheet)
                }
                is DataState.Failure -> {}
            }
        }
    }
}


@Composable
private fun  imageQRCode(
    password: String,
    setShowBottomSheet: (Boolean) -> Unit,
){
    val configuration = LocalConfiguration.current

    Image(
        painter = rememberQrBitmapPainter("error"),
        contentDescription = "DEV Communit Code",
        contentScale = ContentScale.FillBounds,
                modifier = Modifier.width((getWidth(configuration) * 75f / 100f).dp)
                    .height((getWidth(configuration) * 75f / 100f ).dp),
    )

    Spacer(modifier = Modifier.padding(AppMargin.dim4))

    Text(
        text = stringResource(id = R.string.strPassword),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        color = MaterialTheme.colors.primary,
        style = MaterialTheme.typography.h1,
        fontWeight = FontWeight.W600
    )

    Spacer(modifier = Modifier.padding(AppMargin.dim4))

    Text(
        text = password,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        color = colorSilver,
        style = MaterialTheme.typography.h1,
        fontWeight = FontWeight.W800
    )

    Spacer(modifier = Modifier.padding(AppMargin.dim4))

    Box(modifier = Modifier.fillMaxWidth()
        .padding(AppMargin.dim16)) {

        Button(
            onClick = {
                setShowBottomSheet(false)
            },
            shape = RoundedCornerShape(AppCornerShape.corner8),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.strDone),
                style = MaterialTheme.typography.h1,
                color = colorWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

    }

    Spacer(modifier = Modifier.padding(AppMargin.dim8))

}



@Composable
fun rememberQrBitmapPainter(
    content: String,
    size: Dp = 150.dp,
    padding: Dp = 0.dp
): BitmapPainter {

    val density = LocalDensity.current
    val sizePx = with(density) { size.roundToPx() }
    val paddingPx = with(density) { padding.roundToPx() }

    var bitmap by remember(content) {
        mutableStateOf<Bitmap?>(null)
    }

    LaunchedEffect(bitmap) {
        if (bitmap != null) return@LaunchedEffect

        launch(Dispatchers.IO) {
            val qrCodeWriter = QRCodeWriter()

            val encodeHints = mutableMapOf<EncodeHintType, Any?>()
                .apply {
                    this[EncodeHintType.MARGIN] = paddingPx
                }

            val bitmapMatrix = try {
                qrCodeWriter.encode(
                    content, BarcodeFormat.QR_CODE,
                    sizePx, sizePx, encodeHints
                )
            } catch (ex: WriterException) {
                null
            }

            val matrixWidth = bitmapMatrix?.width ?: sizePx
            val matrixHeight = bitmapMatrix?.height ?: sizePx

            val newBitmap = Bitmap.createBitmap(
                bitmapMatrix?.width ?: sizePx,
                bitmapMatrix?.height ?: sizePx,
                Bitmap.Config.ARGB_8888,
            )

            for (x in 0 until matrixWidth) {
                for (y in 0 until matrixHeight) {
                    val shouldColorPixel = bitmapMatrix?.get(x, y) ?: false
                    val pixelColor = if (shouldColorPixel) Color.BLACK else Color.WHITE

                    newBitmap.setPixel(x, y, pixelColor)
                }
            }

            bitmap = newBitmap

        }
    }

    return remember(bitmap) {
        val currentBitmap = bitmap ?: Bitmap.createBitmap(
            sizePx, sizePx,
            Bitmap.Config.ARGB_8888,
        ).apply { eraseColor(Color.TRANSPARENT) }

        BitmapPainter(currentBitmap.asImageBitmap())
    }
}


@Composable
private fun EmptyData() {
    Column(
        modifier = Modifier
            .height(AppSize.size150)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.strThereAreNoTimesYet),
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

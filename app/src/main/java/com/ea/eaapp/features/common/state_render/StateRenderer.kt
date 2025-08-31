package com.ea.eaapp.features.common.state_render

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

enum class StateRendererType {
    // POPUP STATES (DIALOG)
    popupLoadingState,
    popupSuccessState,
    popupErrorState,

    // FULL SCREEN STATED (FULL SCREEN)
    fullScreenLoadingState,
    fullScreenEmptyState,
    fullScreenErrorState,

    // general
    contentState
}

@Composable
fun CustomErrorState(
    uiText: UiText? = null,
    message: String? = null
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_no_internet),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size200)
        )

        val _message = message ?: uiText!!.asString(context)
        Text(
            text = _message,
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim20),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onBackground
        )
    }
}

@Composable
fun CustomLoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
    }
}

@Composable
fun CustomLoadingDialog(
    setShowDialog: (Boolean) -> Unit,
    returnValue: (Boolean) -> Unit
) {
    Dialog(
        onDismissRequest = { setShowDialog(false) },
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.background(MaterialTheme.colors.surface)
        ) {
            CircularProgressIndicator(
                color = MaterialTheme.colors.primary,
                modifier = Modifier.padding(AppMargin.dim16)
            )
        }
    }
}

@Composable
fun CustomEmptyState(
    text: String
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_no_results),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size200)
        )

        Text(
            text = text,
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim20),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onBackground
        )
    }
}

@Composable
fun DataState<*>.ContentScreen(
    returnIsDone: (Boolean) -> Unit = {},
    returnIsError: (Boolean) -> Unit = {},
    isDialog: Boolean = false,
    loading: @Composable () -> Unit = { CustomLoadingState() },
    content: @Composable (Any?) -> Unit = {},
) {
    val isShow = remember {
        mutableStateOf(false)
    }
    when (this) {
        is DataState.Init -> {
            content(null)
        }
        is DataState.Loading -> {
            if (isDialog) {
                CustomLoadingDialog(
                    setShowDialog = { isShow.value },
                    returnValue = {}
                )
            } else {
                loading()
            }
        }
        is DataState.Success<*> -> {
            returnIsDone(true)
            returnIsError(false)
            content(this.data)
        }
        is DataState.Failure -> {
            returnIsDone(false)
            returnIsError(true)
            CustomErrorState(uiText = this.uiText, message = this.message)
        }
    }
}
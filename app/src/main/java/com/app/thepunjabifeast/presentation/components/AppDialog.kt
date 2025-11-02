package com.app.thepunjabifeast.presentation.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.ui.theme.primaryLight

@Composable
fun AppDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    @StringRes dialogTitle: Int,
    @StringRes dialogText: Int,
    @StringRes confirmText: Int,
    @DrawableRes icon: Int,
) {

    AlertDialog(
        icon = {
            Icon(
                painter = painterResource(icon),
                contentDescription = stringResource(R.string.login_with_gmail),
                tint = primaryLight,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.icon_dialog))
            )
        },
        title = {
            Text(
                text = stringResource(dialogTitle),
                style = TextStyle(
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily(Font(R.font.cabin_bold)),
                    fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_heading).toSp() },
                ),
            )
        },
        text = {
            Text(
                text = stringResource(dialogText),
                style = TextStyle(
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily(Font(R.font.cabin_medium)),
                    fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
                ),
            )
        },
        onDismissRequest = {
            onDismissRequest()
        },
        confirmButton = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                AppButton(
                    confirmText,
                    onClick = { onConfirmation() },
                    isEnable = true,
                    modifier = Modifier
                        .padding(top = dimensionResource(R.dimen.padding_small))
                )
            }
        }
    )
}

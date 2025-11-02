package com.app.thepunjabifeast.presentation.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.app.thepunjabifeast.R

@Composable
fun AppLargeText(
    @StringRes text: Int,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenHeightDp = configuration.screenHeightDp.dp
    val spacerHeight = screenHeightDp * 0.15f
    val spacerHeightDefault = screenHeightDp * 0.05f

    Spacer(modifier = Modifier.height(spacerHeight))

    Text(
        text = stringResource(text),
        style = TextStyle(
            textAlign = TextAlign.Center,
            color = Color.Black,
            fontFamily = FontFamily(Font(R.font.cabin_bold)),
            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_large).toSp() },
        ),
    )

    Spacer(modifier = Modifier.height(spacerHeightDefault))
}
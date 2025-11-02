package com.app.thepunjabifeast.presentation.auth.phone_verification

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.presentation.components.AppButton
import com.app.thepunjabifeast.presentation.components.AppLargeText
import com.app.thepunjabifeast.presentation.components.gradientColors
import com.app.thepunjabifeast.ui.theme.Shapes
import com.app.thepunjabifeast.ui.theme.secondaryContainerLight
import kotlinx.serialization.Serializable

@Serializable
object OTPVerificationRoute

@Preview
@Composable
fun OTPVerificationScreen(modifier: Modifier = Modifier) {
    val otp = rememberTextFieldState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientColors)
            .padding(horizontal = dimensionResource(R.dimen.padding_20)),
        horizontalAlignment = Alignment.CenterHorizontally,
     //   verticalArrangement = Arrangement.Center
    ) {

        AppLargeText(
            R.string.verify_otp
        )

        Text(
            text = stringResource(R.string.enter_otp),
            style = TextStyle(
                textAlign = TextAlign.Center,
                color = Color.Black,
                fontFamily = FontFamily(Font(R.font.cabin_regular)),
                fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
            ),
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_default)))

        BasicTextField(
            state = otp,
            modifier = modifier
                .semantics {
                    contentType = ContentType.SmsOtpCode
                },
            inputTransformation = InputTransformation.maxLength(6),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            lineLimits = TextFieldLineLimits.SingleLine,
            decorator = {
                val otpCode = otp.text.toString()

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(6) { index ->
                        Digit(otpCode.getOrElse(index) { ' ' })
                    }
                }
            },
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

        AppButton(
            R.string.verify,
            onClick = {
              //  openOtpScreen()
                //   forgotViewModel.sendEmail(showErrorSnackBar)
            },
            isEnable = true,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = dimensionResource(R.dimen.padding_small))
        )
    }
}

@Composable
fun Digit(
    number: Char,
    modifier: Modifier = Modifier
) {
    Box(
        Modifier
            .size(48.dp)
            .border(1.5.dp, Color.Gray, Shapes.medium)
            .background(secondaryContainerLight, Shapes.medium)
    ) {
        Text(
            text = number.toString(),
            fontSize = 24.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
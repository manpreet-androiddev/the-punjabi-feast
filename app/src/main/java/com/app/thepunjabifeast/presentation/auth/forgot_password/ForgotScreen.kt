package com.app.thepunjabifeast.presentation.auth.forgot_password

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.model.ErrorMessage
import com.app.thepunjabifeast.helpers.PhoneNumberOutputTransformation
import com.app.thepunjabifeast.presentation.components.AppButton
import com.app.thepunjabifeast.presentation.components.AppLargeText
import com.app.thepunjabifeast.presentation.components.EditTextField
import com.app.thepunjabifeast.presentation.components.gradientColors
import kotlinx.serialization.Serializable

@Serializable
object ForgotRoute

@Composable
fun ForgotScreen(
    showErrorSnackBar: (ErrorMessage) -> Unit,
    forgotViewModel: ForgotViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientColors)
            .padding(horizontal = dimensionResource(R.dimen.padding_20)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppLargeText(
            R.string.forgot_password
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

        EditTextField(
            label = if (forgotViewModel.isValidEmail) R.string.wrong_email else R.string.email,
            leadingIcon = Icons.Filled.Email,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            onKeyBoardDone = {},
            isError = !forgotViewModel.isValidEmail,
            inputTransformation = InputTransformation,
            value = forgotViewModel.email,
            readOnly = false,
            outputTransformation = OutputTransformation {}
        )

        EditTextField(
            label = R.string.user_phone,
            leadingIcon = Icons.Filled.Call,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
            ),
            onKeyBoardDone = {},
            isError = !forgotViewModel.isValidPhoneNumber,
            inputTransformation = InputTransformation.maxLength(9),
            value = forgotViewModel.phoneNumber,
            readOnly = false,
            outputTransformation = PhoneNumberOutputTransformation()
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

        AppButton(
            R.string.send,
            onClick = {
                forgotViewModel.sendEmail(showErrorSnackBar)
            },
            isEnable = forgotViewModel.isValidEmail,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = dimensionResource(R.dimen.padding_small))
        )
    }
}





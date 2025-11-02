package com.app.thepunjabifeast.presentation.auth.phone_verification

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.model.ErrorMessage
import com.app.thepunjabifeast.presentation.components.AppButton
import com.app.thepunjabifeast.presentation.components.AppLargeText
import com.app.thepunjabifeast.presentation.components.gradientColors
import com.app.thepunjabifeast.ui.theme.Shapes
import com.app.thepunjabifeast.ui.theme.errorLight
import com.app.thepunjabifeast.ui.theme.primaryLight
import com.rejowan.ccpc.CCPUtils
import com.rejowan.ccpc.CountryCodePickerTextField
import kotlinx.serialization.Serializable

@Serializable
object PhoneVerificationRoute

@Composable
fun PhoneVerificationScreen(
    context: Context,
    showErrorSnackBar: (ErrorMessage) -> Unit,
    openOtpScreen: () -> Unit,
    viewModel: PhoneVerificationViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    // automatic country detection
    if (!LocalInspectionMode.current) {
        CCPUtils.getCountryAutomatically(context = LocalContext.current).let {
            it?.let {
                viewModel.updateCountry(it)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientColors)
            .padding(horizontal = dimensionResource(R.dimen.padding_20)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        AppLargeText(
            R.string.verify_phone
        )

        CountryCodePickerTextField(
            modifier = Modifier
                .fillMaxWidth(),
            enabled = true,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Done
            ),
            textStyle = MaterialTheme.typography.bodyMedium,
            trailingIcon = {
                IconButton(onClick = {  viewModel.updatePhoneNumber("") }) {
                    Icon(
                        imageVector = Icons.Filled.Clear,
                        contentDescription = stringResource(R.string.clear)
                    )
                }
            },
            label = {
                Text(
                    text = "Phone Number", style = MaterialTheme.typography.bodyMedium
                )
            },
            showError = !viewModel.isValidPhoneNumber,
            shape = Shapes.small,
            onValueChange = { _, value, _ ->
                viewModel.updatePhoneNumber(value)
            },
            number = viewModel.phoneNumber,
            selectedCountry = viewModel.country,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primaryLight,
                unfocusedBorderColor = primaryLight,
                disabledBorderColor = Color.LightGray,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Black,
                errorBorderColor = errorLight
            ),
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

        AppButton(
            R.string.next,
            onClick = {
                openOtpScreen()
                //   forgotViewModel.sendEmail(showErrorSnackBar)
            },
            isEnable = viewModel.isValidPhoneNumber,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = dimensionResource(R.dimen.padding_small))
        )
    }
}


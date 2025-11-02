package com.app.thepunjabifeast.presentation.auth.phone_verification

import android.app.Application
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.app.thepunjabifeast.data.model.ApiResult
import com.app.thepunjabifeast.data.model.ErrorMessage
import com.app.thepunjabifeast.data.repository.AuthRepository
import com.app.thepunjabifeast.helpers.BaseViewModel
import com.app.thepunjabifeast.helpers.NetworkStatusHelper
import com.app.thepunjabifeast.helpers.ValidationHelper
import com.rejowan.ccpc.Country
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PhoneVerificationViewModel @Inject constructor(
    private val repository: AuthRepository,
    private val validationHelper: ValidationHelper,
    networkStatusHelper: NetworkStatusHelper,
    private val applicationContext: Application
) : BaseViewModel<ApiResult>(networkStatusHelper, applicationContext) {

    var phoneNumber by mutableStateOf("")
        private set

    var country by mutableStateOf(Country.Australia)
        private set

    val isValidPhoneNumber by derivedStateOf {
        if (phoneNumber.isNotEmpty()) {
            validationHelper.isValidPhoneNumber(phoneNumber)
        } else false
    }

    fun updatePhoneNumber(newNumber: String) {
        if (newNumber.length <= 9 && newNumber.all { it.isDigit() }) {
            phoneNumber = newNumber
        }
    }

    fun updateCountry(newCountry: Country) {
        country = newCountry
    }

    fun phoneVerificationRequest(showSnackBarError: (ErrorMessage) -> Unit) {
        viewModelScope.launch {
            /* executeRequest(showSnackBarError) {
                 val response = repository.signUp(

                 )
                 Log.d("firebase signup:", response.toString())
                 ApiResult.FirebaseSignInResponse(response)
             }*/
        }
    }
}
package com.app.thepunjabifeast

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import android.view.WindowManager
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.app.thepunjabifeast.presentation.auth.LoginSignup
import com.app.thepunjabifeast.presentation.MainViewModel
import com.app.thepunjabifeast.data.model.ErrorMessage
import com.app.thepunjabifeast.presentation.intro.AppIntroRoute
import com.app.thepunjabifeast.ui.theme.ThePunjabiFeastTheme
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.app.thepunjabifeast.presentation.auth.AuthRoute
import com.app.thepunjabifeast.presentation.auth.forgot_password.ForgotRoute
import com.app.thepunjabifeast.presentation.auth.forgot_password.ForgotScreen
import com.app.thepunjabifeast.presentation.auth.phone_verification.OTPVerificationRoute
import com.app.thepunjabifeast.presentation.auth.phone_verification.OTPVerificationScreen
import com.app.thepunjabifeast.presentation.auth.phone_verification.PhoneVerificationRoute
import com.app.thepunjabifeast.presentation.auth.phone_verification.PhoneVerificationScreen
import com.app.thepunjabifeast.presentation.biometric.FingerBiometric
import com.app.thepunjabifeast.presentation.home.HomeRoute
import com.app.thepunjabifeast.presentation.home.HomeScreen
import com.app.thepunjabifeast.presentation.intro.PFMainPager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

// IwzAf2v5oZwJ7rK8l1aaGayO4 -> twitter key
// 7YgakNYpGjzJJJBoRl9lFMzhOe6h8E4QT2UPzfd3Kj615m7UgT -> twitter secret
// https://punjabifeast-b10a5.firebaseapp.com/__/auth/handler -> callback url

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MainViewModel>()
   /* private val promptManager by lazy {
        BiometricPromptManager(this)
    }*/

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        installSplashScreen().apply {
            setKeepOnScreenCondition {
                !viewModel.isReady.value
            }

            setOnExitAnimationListener { screen ->
                AnimatorSet().apply {
                    playTogether(
                        ObjectAnimator.ofFloat(screen.iconView, View.SCALE_X, 0.4f, 0f),
                        ObjectAnimator.ofFloat(screen.iconView, View.SCALE_Y, 0.4f, 0f)
                    )
                    interpolator = OvershootInterpolator()
                    duration = 500
                    doOnEnd { screen.remove() }
                }.start()
            }
        }

        enableEdgeToEdge()
        setSoftInputMode()

        setContent {
            WindowCompat.setDecorFitsSystemWindows(window, false)
            val windowSize = calculateWindowSizeClass(this)
           // val windowSize = currentWindowAdaptiveInfo().windowSizeClass

            AppContent(windowSize = windowSize)
        }
    }

    @Composable
    fun AppContent(
        windowSize: WindowSizeClass,
        modifier: Modifier = Modifier
    ) {
        val scope = rememberCoroutineScope()
        val snackBarHostState = remember { SnackbarHostState() }
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()

        ThePunjabiFeastTheme {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Scaffold(
                    snackbarHost = { SnackbarHost(hostState = snackBarHostState) },
                    modifier = Modifier.fillMaxSize(),
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeRoute,
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable<AppIntroRoute> { PFMainPager(
                            openAuthScreen = {
                                navController.popBackStack()
                                navController.navigate(AuthRoute) { launchSingleTop = true }
                            }
                        ) }

                        composable<AuthRoute> {
                            LoginSignup(
                                openHomeScreen = {
                                      navController.navigate(HomeRoute) { launchSingleTop = true }
                                },
                                openForgotScreen = {
                                    navController.navigate(ForgotRoute) { launchSingleTop = true }
                                },
                                openPhoneVerification = {
                                    navController.navigate(PhoneVerificationRoute) { launchSingleTop = true }
                                },
                                showErrorSnackBar = { errorMessage ->
                                    val message = getErrorMessage(errorMessage)
                                    scope.launch { snackBarHostState.showSnackbar(message) }
                                },
                                activity = this@MainActivity,
                            )
                        }

                        composable<ForgotRoute> {
                            ForgotScreen(
                                showErrorSnackBar = { errorMessage ->
                                    val message = getErrorMessage(errorMessage)
                                    scope.launch { snackBarHostState.showSnackbar(message) }
                                } ,
                            )
                        }

                        composable<PhoneVerificationRoute> {

                            val context = LocalContext.current

                            PhoneVerificationScreen(
                                context = context,
                                showErrorSnackBar = { errorMessage ->
                                    val message = getErrorMessage(errorMessage)
                                    scope.launch { snackBarHostState.showSnackbar(message) }
                                },
                                openOtpScreen = {
                                    navController.navigate(OTPVerificationRoute) { launchSingleTop = true }
                                },
                            )
                        }

                        composable<OTPVerificationRoute> {
                            OTPVerificationScreen()
                        }

                        composable<HomeRoute> {
                            HomeScreen(windowSize = windowSize)
                        }

                        composable<FingerBiometric> {
                            /* FingerBiometric(
                                 promptManager = promptManager,
                                 modifier = Modifier.padding(innerPadding)
                             )*/
                        }

                        /*composable<TestRoute> {
                            TestScreen()
                        }*/
                    }
                }
            }
        }
    }

    private fun setSoftInputMode() {
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING)
    }

    private fun getErrorMessage(error: ErrorMessage): String {
        return when (error) {
            is ErrorMessage.StringError -> error.message
            is ErrorMessage.IdError -> this@MainActivity.getString(error.message)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PunjabiFeastAppBar(
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { },
        //colors ={},
        modifier = modifier,
        navigationIcon = {
            if(canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

/*
@Composable
fun Greeting(modifier: Modifier = Modifier) {
    Log.i(TAG, BuildConfig.BUILD_TIME)
     Log.i(TAG, getString(R.string.build_time))

     storePassword = System.getenv("KSTOREPWD")
     keyPassword = System.getenv("KEYPWD")

     val contentUri: Uri = FileProvider.getUriForFile(context, BuildConfig.FILES_AUTHORITY, myFile)
}
*/

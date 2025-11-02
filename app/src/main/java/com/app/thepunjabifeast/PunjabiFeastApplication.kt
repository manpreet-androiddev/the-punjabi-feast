package com.app.thepunjabifeast

import android.app.Application
import com.app.thepunjabifeast.presentation.CrashReportingTree
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber


/*private const val LAYOUT_PREFERENCE_NAME = "layout_preferences"
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = LAYOUT_PREFERENCE_NAME
)*/

@HiltAndroidApp
class PunjabiFeastApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        // userPreferencesRepository = UserPreferencesRepository(dataStore)
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree()) // Logs to Logcat
        } else {
            // Optional: Add crash reporting tree for release
            Timber.plant(CrashReportingTree())
        }
    }
}
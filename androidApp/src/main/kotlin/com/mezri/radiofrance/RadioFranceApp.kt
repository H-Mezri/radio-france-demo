package com.mezri.radiofrance

import android.app.Application
import org.koin.android.ext.koin.androidContext

class RadioFranceApp : Application() {
    override fun onCreate() {
        super.onCreate()
        setupDI(isDebug = BuildConfig.DEBUG) {
            androidContext(this@RadioFranceApp)
        }
    }
}
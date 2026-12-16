package com.mezri.radiofrance

import android.app.Application

class RadioFranceApp : Application() {
    override fun onCreate() {
        super.onCreate()
        setupDI(isDebug = BuildConfig.DEBUG)
    }
}
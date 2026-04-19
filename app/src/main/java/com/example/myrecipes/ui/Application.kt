package com.example.myrecipes.ui

import android.app.Application
import com.example.myrecipes.BuildConfig
import com.example.myrecipes.core.util.logging.DebugTree
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class Application: Application() {

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.Forest.plant(DebugTree())
        }
    }
}
package com.hoods.nexusai

import android.app.Application
import com.hoods.nexusai.di.appModule
import com.hoods.nexusai.di.databaseModule
import com.hoods.nexusai.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class NexusAiApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@NexusAiApplication)
            modules(databaseModule, networkModule, appModule)
        }
    }
}

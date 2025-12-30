package com.example.firstapplication

import android.app.Application
import com.example.firstapplication.data.di.dataModule
import com.example.firstapplication.domain.di.domainModule
import com.example.firstapplication.ui.di.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App: Application() {
    override fun onCreate() {
        super.onCreate()


        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@App)

            modules(
                dataModule,
                domainModule,
                uiModule
            )
        }
    }
}
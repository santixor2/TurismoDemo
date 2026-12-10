package com.turismolgsm.app.app

import android.app.Application
import com.turismolgsm.app.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class TurismoApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@TurismoApp)
        }
    }
}

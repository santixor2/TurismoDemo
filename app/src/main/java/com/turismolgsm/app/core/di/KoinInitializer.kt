package com.turismolgsm.app.core.di

import com.turismolgsm.app.feature.maps.di.mapModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

fun initKoin(config: (KoinApplication.() -> Unit)? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            coreModule,
            mapModule
        )
    }
}

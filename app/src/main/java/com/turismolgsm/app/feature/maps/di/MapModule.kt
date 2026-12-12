package com.turismolgsm.app.feature.maps.di

import com.turismolgsm.app.feature.maps.presentation.viewmodel.MapViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val mapModule = module {
    factoryOf(::MapViewModel)
}
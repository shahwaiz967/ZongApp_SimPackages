package com.example.zongapp.data.di

import com.example.zongapp.data.repo.DataUsageRepo
import com.example.zongapp.data.repo.FourGOnlyRepo
import com.example.zongapp.data.repo.NetSpeedRepo
import com.example.zongapp.features.viewmodel.DataUsageViewModel
import com.example.zongapp.features.viewmodel.FourGOnlyViewModel
import com.example.zongapp.features.viewmodel.NetSpeedViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::NetSpeedViewModel)
    factoryOf(::NetSpeedRepo)
    viewModelOf(::DataUsageViewModel)
    factoryOf(::DataUsageRepo)
    viewModelOf(::FourGOnlyViewModel)
    factoryOf(::FourGOnlyRepo)
}



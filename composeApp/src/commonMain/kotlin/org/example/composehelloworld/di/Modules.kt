package org.example.composehelloworld.di

import org.example.composehelloworld.dependencies.MyRepository
import org.example.composehelloworld.dependencies.MyRepositoryImpl
import org.example.composehelloworld.dependencies.MyViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val sharedModule = module {
//    single {
//        MyRepositoryImpl(get())
//    }.bind<MyRepository>()
    singleOf(::MyRepositoryImpl).bind<MyRepository>()
    viewModelOf(::MyViewModel)
}

expect val platformModule: Module
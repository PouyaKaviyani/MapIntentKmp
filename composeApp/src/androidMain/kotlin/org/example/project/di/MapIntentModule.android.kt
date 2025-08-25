package org.example.project.di

import org.example.project.map.Map
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val platformDataModule = module{
    singleOf(::Map)
}
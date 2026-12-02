package br.edu.utfpr.kmptracker.di

import br.edu.utfpr.kmptracker.data.local.databaseBuilder
import br.edu.utfpr.kmptracker.platform.AndroidShareService
import br.edu.utfpr.kmptracker.platform.ShareService
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single { databaseBuilder(androidContext()) }
    single<ShareService> { AndroidShareService(androidContext()) }
}

package br.edu.utfpr.kmptracker.di

import br.edu.utfpr.kmptracker.config.Secrets
import br.edu.utfpr.kmptracker.data.GameRepository
import br.edu.utfpr.kmptracker.data.local.AppDatabase
import br.edu.utfpr.kmptracker.data.local.buildDatabase
import br.edu.utfpr.kmptracker.data.remote.RawgApi
import br.edu.utfpr.kmptracker.data.remote.createHttpClient
import br.edu.utfpr.kmptracker.ui.detail.DetailViewModel
import br.edu.utfpr.kmptracker.ui.discover.DiscoverViewModel
import br.edu.utfpr.kmptracker.ui.library.LibraryViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.includes
import org.koin.dsl.module

/** Preenchido por cada plataforma: construtor do banco e serviços nativos. */
expect fun platformModule(): Module

val dataModule = module {
    single { createHttpClient(apiKey = Secrets.RAWG_API_KEY) }
    single { RawgApi(get()) }
    single<AppDatabase> { buildDatabase(get()) }
    single { get<AppDatabase>().gameDao() }
    single { GameRepository(api = get(), dao = get()) }
}

val uiModule = module {
    viewModelOf(::DiscoverViewModel)
    viewModelOf(::LibraryViewModel)
    viewModel { (gameId: Int) -> DetailViewModel(gameId, get()) }
}

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.let { includes(it) }
        modules(dataModule, uiModule, platformModule())
    }
}

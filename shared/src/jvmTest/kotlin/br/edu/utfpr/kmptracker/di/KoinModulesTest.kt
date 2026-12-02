package br.edu.utfpr.kmptracker.di

import androidx.room3.Room
import br.edu.utfpr.kmptracker.data.GameRepository
import br.edu.utfpr.kmptracker.data.local.AppDatabase
import br.edu.utfpr.kmptracker.platform.ShareService
import br.edu.utfpr.kmptracker.ui.detail.DetailViewModel
import br.edu.utfpr.kmptracker.ui.discover.DiscoverViewModel
import br.edu.utfpr.kmptracker.ui.library.LibraryViewModel
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.parameter.parametersOf
import org.koin.dsl.koinApplication
import org.koin.dsl.module

@OptIn(ExperimentalCoroutinesApi::class)
class KoinModulesTest {

    @BeforeTest
    fun setUp() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun todasAsDependenciasSaoResolvidas() {
        val koin = koinApplication {
            modules(
                dataModule,
                uiModule,
                platformModule(), // o módulo real do desktop
                // sobrescreve só o banco: memória em vez de arquivo
                module { single { Room.inMemoryDatabaseBuilder<AppDatabase>() } },
            )
        }.koin

        koin.get<GameRepository>()
        koin.get<ShareService>()
        koin.get<DiscoverViewModel>()
        koin.get<LibraryViewModel>()
        koin.get<DetailViewModel> { parametersOf(3328) }
        koin.close()
    }
}

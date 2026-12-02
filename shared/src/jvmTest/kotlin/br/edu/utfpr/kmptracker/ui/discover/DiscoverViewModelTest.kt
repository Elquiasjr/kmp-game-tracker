package br.edu.utfpr.kmptracker.ui.discover

import br.edu.utfpr.kmptracker.data.GameRepository
import br.edu.utfpr.kmptracker.data.inMemoryDatabase
import br.edu.utfpr.kmptracker.data.remote.fakeRawgApi
import io.ktor.http.HttpStatusCode
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class DiscoverViewModelTest {

    private val database = inMemoryDatabase()

    @BeforeTest
    fun setUp() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
        database.close()
    }

    @Test
    fun digitarUmNomeMostraOsJogosEncontrados() = runTest {
        val viewModel = DiscoverViewModel(GameRepository(fakeRawgApi(), database.gameDao()))

        viewModel.onQueryChange("witcher")
        val state = viewModel.uiState.first { it.games.isNotEmpty() }

        assertEquals("witcher", state.query)
        assertEquals("The Witcher 3: Wild Hunt", state.games.single().name)
        assertNull(state.offlineMessage)
    }

    @Test
    fun falhaDeRedeMostraOAvisoOffline() = runTest {
        val offlineApi = fakeRawgApi(body = "{}", status = HttpStatusCode.ServiceUnavailable)
        val viewModel = DiscoverViewModel(GameRepository(offlineApi, database.gameDao()))

        val state = viewModel.uiState.first { it.offlineMessage != null }

        assertEquals("Sem conexão com a RAWG: exibindo jogos salvos", state.offlineMessage)
    }
}

package br.edu.utfpr.kmptracker.data

import br.edu.utfpr.kmptracker.data.remote.RawgApi
import br.edu.utfpr.kmptracker.data.remote.fakeRawgApi
import br.edu.utfpr.kmptracker.domain.GameStatus
import io.ktor.http.HttpStatusCode
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.time.Clock
import kotlin.time.Instant
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

class GameRepositoryTest {

    private val database = inMemoryDatabase()
    private val fixedClock = object : Clock {
        override fun now() = Instant.fromEpochMilliseconds(1_000)
    }

    private fun repository(api: RawgApi) =
        GameRepository(api = api, dao = database.gameDao(), clock = fixedClock)

    @AfterTest
    fun closeDatabase() = database.close()

    @Test
    fun buscaBemSucedidaPreencheOCache() = runTest {
        val repo = repository(fakeRawgApi())

        assertTrue(repo.refreshSearch("witcher").isSuccess)

        val cached = repo.searchCached("witcher").first().single()
        assertEquals("The Witcher 3: Wild Hunt", cached.name)
        assertEquals("2015", cached.releaseYear)
    }

    @Test
    fun falhaDeRedeMantemOCacheAnterior() = runTest {
        repository(fakeRawgApi()).refreshSearch("witcher")
        val offline = repository(
            fakeRawgApi(body = "{}", status = HttpStatusCode.ServiceUnavailable),
        )

        assertTrue(offline.refreshSearch("witcher").isFailure)
        assertEquals(1, offline.searchCached("witcher").first().size)
    }

    @Test
    fun statusEntraESaiDaBiblioteca() = runTest {
        val repo = repository(fakeRawgApi())
        repo.refreshSearch("witcher")

        repo.setStatus(gameId = 3328, status = GameStatus.PLAYING)
        assertEquals(GameStatus.PLAYING, repo.observeLibrary().first().single().status)

        repo.setStatus(gameId = 3328, status = null)
        assertTrue(repo.observeLibrary().first().isEmpty())
    }
}

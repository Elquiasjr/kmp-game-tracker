package br.edu.utfpr.kmptracker.data.remote

import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.HttpRequestData
import io.ktor.http.HttpStatusCode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlinx.coroutines.test.runTest

class RawgApiTest {

    @Test
    fun buscaEnviaChaveETermoELeAResposta() = runTest {
        val requests = mutableListOf<HttpRequestData>()
        val response = fakeRawgApi(requests = requests).searchGames("witcher")

        val game = response.results.single()
        assertEquals("The Witcher 3: Wild Hunt", game.name)
        assertEquals(listOf("Action", "RPG"), game.genres.map { it.name })
        assertNull(game.descriptionRaw) // a lista não traz descrição

        val url = requests.single().url
        assertEquals("/api/games", url.encodedPath)
        assertEquals("chave-de-teste", url.parameters["key"])
        assertEquals("witcher", url.parameters["search"])
        assertEquals("20", url.parameters["page_size"])
    }

    @Test
    fun buscaVaziaPedeOsJogosMaisAdicionados() = runTest {
        val requests = mutableListOf<HttpRequestData>()
        fakeRawgApi(requests = requests).searchGames("")

        assertEquals("-added", requests.single().url.parameters["ordering"])
        assertNull(requests.single().url.parameters["search"])
    }

    @Test
    fun erroDoServidorViraExcecao() = runTest {
        val api = fakeRawgApi(body = "{}", status = HttpStatusCode.InternalServerError)
        assertFailsWith<ServerResponseException> { api.searchGames("witcher") }
    }
}

package br.edu.utfpr.kmptracker.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.HttpRequestData
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf

/** Resposta no formato de GET /games, reduzida aos campos que o app usa. */
val SEARCH_WITCHER_JSON = """
    {
      "count": 1,
      "next": null,
      "results": [
        {
          "id": 3328,
          "slug": "the-witcher-3-wild-hunt",
          "name": "The Witcher 3: Wild Hunt",
          "released": "2015-05-18",
          "background_image": null,
          "rating": 4.66,
          "metacritic": 92,
          "playtime": 46,
          "genres": [{ "id": 4, "name": "Action" }, { "id": 5, "name": "RPG" }]
        }
      ]
    }
""".trimIndent()

/** RawgApi com a configuração real do app, falando com um servidor simulado. */
fun fakeRawgApi(
    body: String = SEARCH_WITCHER_JSON,
    status: HttpStatusCode = HttpStatusCode.OK,
    requests: MutableList<HttpRequestData> = mutableListOf(),
): RawgApi {
    val engine = MockEngine { request ->
        requests += request // guarda a requisição para o teste inspecionar
        respond(
            content = body,
            status = status,
            headers = headersOf(HttpHeaders.ContentType, "application/json"),
        )
    }
    return RawgApi(HttpClient(engine) { rawgDefaults(apiKey = "chave-de-teste") })
}

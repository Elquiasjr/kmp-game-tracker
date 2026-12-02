package br.edu.utfpr.kmptracker.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/** Configuração do cliente, reaproveitada pelos testes com o MockEngine. */
fun HttpClientConfig<*>.rawgDefaults(apiKey: String) {
    expectSuccess = true // respostas 4xx e 5xx viram exceções
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true }) // a RAWG devolve muitos campos que o app não usa
    }
    install(HttpTimeout) { requestTimeoutMillis = 15_000 }
    defaultRequest {
        url("https://api.rawg.io/api/")
        url.parameters.append("key", apiKey) // a chave vai em toda requisição
    }
}

// Sem engine explícito: cada plataforma usa o da sua dependência
// (OkHttp no Android e no desktop, Darwin no iOS).
fun createHttpClient(apiKey: String): HttpClient =
    HttpClient { rawgDefaults(apiKey) }

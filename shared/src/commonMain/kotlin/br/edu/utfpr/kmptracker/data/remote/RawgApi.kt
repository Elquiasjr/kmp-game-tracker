package br.edu.utfpr.kmptracker.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class RawgApi(private val client: HttpClient) {

    suspend fun searchGames(query: String, pageSize: Int = 20): GamesResponseDto =
        client.get("games") {
            parameter("page_size", pageSize)
            if (query.isBlank()) parameter("ordering", "-added")
            else parameter("search", query)
        }.body()

    suspend fun gameDetails(id: Int): GameDto =
        client.get("games/$id").body()
}

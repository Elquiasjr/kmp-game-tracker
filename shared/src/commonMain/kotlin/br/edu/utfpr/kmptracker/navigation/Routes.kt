package br.edu.utfpr.kmptracker.navigation

import kotlinx.serialization.Serializable

// Rotas tipadas do Navigation Compose: os argumentos viajam como propriedades.
@Serializable data object DiscoverRoute
@Serializable data object LibraryRoute
@Serializable data class DetailRoute(val gameId: Int)
@Serializable data class WebsiteRoute(val url: String)

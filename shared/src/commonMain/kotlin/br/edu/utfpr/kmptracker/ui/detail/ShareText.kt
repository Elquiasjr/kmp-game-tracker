package br.edu.utfpr.kmptracker.ui.detail

import br.edu.utfpr.kmptracker.domain.Game

/** Nome do jogo e site oficial; sem site informado, vai o endereço da RAWG. */
fun Game.shareText(): String {
    val link = website?.takeIf { it.isNotBlank() } ?: "https://rawg.io"
    return "$name — $link"
}

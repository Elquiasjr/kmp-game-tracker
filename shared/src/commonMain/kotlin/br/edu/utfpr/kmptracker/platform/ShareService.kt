package br.edu.utfpr.kmptracker.platform

/** O que aconteceu ao compartilhar; a tela usa isso para avisar o usuário. */
enum class ShareResult { SHEET_OPENED, COPIED_TO_CLIPBOARD }

interface ShareService {
    fun share(text: String): ShareResult
}

package br.edu.utfpr.kmptracker.platform

import android.content.Context
import android.content.Intent

class AndroidShareService(private val context: Context) : ShareService {
    override fun share(text: String): ShareResult {
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        // O Context do Koin é o da aplicação: sem NEW_TASK, o Android lança exceção.
        val chooser = Intent.createChooser(send, null).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
        return ShareResult.SHEET_OPENED
    }
}

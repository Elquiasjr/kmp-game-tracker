package br.edu.utfpr.kmptracker.ui.website

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler

// O Compose para desktop não tem componente web pronto: abre o navegador padrão.
@Composable
actual fun GameWebsite(url: String, modifier: Modifier) {
    val uriHandler = LocalUriHandler.current
    Box(modifier, contentAlignment = Alignment.Center) {
        OutlinedButton(onClick = { uriHandler.openUri(url) }) {
            Text("Abrir no navegador")
        }
    }
}

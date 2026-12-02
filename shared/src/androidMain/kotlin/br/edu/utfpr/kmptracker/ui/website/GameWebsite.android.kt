package br.edu.utfpr.kmptracker.ui.website

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
actual fun GameWebsite(url: String, modifier: Modifier) {
    AndroidView(
        factory = { context ->
            WebView(context).apply {
                webViewClient = WebViewClient() // mantém a navegação dentro do app
                loadUrl(url)
            }
        },
        modifier = modifier,
    )
}

package br.edu.utfpr.kmptracker.ui.website

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest
import platform.WebKit.WKWebView

@Composable
actual fun GameWebsite(url: String, modifier: Modifier) {
    UIKitView(
        factory = {
            WKWebView().apply {
                // "uRL" vem da conversão automática do inicializador initWithURL:
                loadRequest(NSURLRequest(uRL = NSURL(string = url)))
            }
        },
        modifier = modifier,
    )
}

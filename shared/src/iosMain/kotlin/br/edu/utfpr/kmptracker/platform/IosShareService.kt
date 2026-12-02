package br.edu.utfpr.kmptracker.platform

import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.popoverPresentationController

class IosShareService : ShareService {
    override fun share(text: String): ShareResult {
        // keyWindow está obsoleta desde o iOS 13, mas funciona em apps com uma única janela.
        val root = UIApplication.sharedApplication.keyWindow?.rootViewController
        val sheet = UIActivityViewController(
            activityItems = listOf(text),
            applicationActivities = null,
        )
        // No iPad, a folha abre como popover e precisa de uma âncora
        sheet.popoverPresentationController?.sourceView = root?.view
        root?.presentViewController(sheet, animated = true, completion = null)
        return ShareResult.SHEET_OPENED
    }
}

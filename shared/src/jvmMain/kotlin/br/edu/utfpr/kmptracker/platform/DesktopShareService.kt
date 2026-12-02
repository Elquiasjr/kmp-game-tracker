package br.edu.utfpr.kmptracker.platform

import java.awt.Toolkit
import java.awt.datatransfer.StringSelection

class DesktopShareService : ShareService {
    override fun share(text: String): ShareResult {
        Toolkit.getDefaultToolkit().systemClipboard.setContents(StringSelection(text), null)
        return ShareResult.COPIED_TO_CLIPBOARD
    }
}

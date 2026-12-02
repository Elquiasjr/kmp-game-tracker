package br.edu.utfpr.kmptracker

import platform.UIKit.UIDevice

// API do UIKit chamada diretamente do Kotlin (interoperabilidade com Objective-C).
class IOSPlatform : Platform {
    override val name: String =
        UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

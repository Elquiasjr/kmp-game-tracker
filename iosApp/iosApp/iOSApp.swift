import SwiftUI
import Shared

@main
struct iOSApp: App {
    init() {
        // initKoinIos() chega ao Swift como doInitKoinIos(): nomes que começam
        // com "init" ganham o prefixo "do" na ponte Objective-C.
        KoinIosKt.doInitKoinIos()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

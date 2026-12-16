import SwiftUI
import Shared

@main
struct iOSApp: App {
    init() {
        #if DEBUG
        DIKt.setupDI(isDebug: true)
        #else
        DIKt.setupDI(isDebug: false)
        #endif
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
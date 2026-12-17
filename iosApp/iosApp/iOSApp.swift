import SwiftUI
import Shared

@main
struct iOSApp: App {
    init() {
        #if DEBUG
        DIKt.setupDI(isDebug: true, platformConfig: { _ in })
        #else
        DIKt.setupDI(isDebug: false, platformConfig: { _ in })
        #endif
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
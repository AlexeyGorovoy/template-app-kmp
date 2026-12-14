import Shared
import SwiftUI

/// The counterpart of `TemplateApplication` and `MainActivity` on Android.
@main
struct iOSApp: App {

    init() {
        #if DEBUG
        IosApiKt.startSharedCode(isDebug: true)
        #else
        IosApiKt.startSharedCode(isDebug: false)
        #endif
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

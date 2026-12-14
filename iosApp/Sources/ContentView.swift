import Shared
import SwiftUI

/// Ties the shared ViewModels to the lifetime of a SwiftUI screen.
final class ViewModelsOwner: ObservableObject {

    let viewModels = ScreenViewModels()

    deinit {
        viewModels.clear()
    }
}

/// Placeholder. It proves that Swift can create a shared ViewModel, which loads the
/// repositories on creation. The real list screen still has to be written in SwiftUI.
struct ContentView: View {

    @StateObject private var owner = ViewModelsOwner()

    var body: some View {
        Text("Shared Kotlin code is linked")
            .onAppear {
                _ = owner.viewModels.repoList(query: "android")
            }
    }
}

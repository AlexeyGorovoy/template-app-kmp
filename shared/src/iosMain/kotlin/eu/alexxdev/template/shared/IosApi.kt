package eu.alexxdev.template.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import eu.alexxdev.template.core.common.AppConfig
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailViewModel
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListViewModel
import org.koin.core.parameter.parametersOf
import org.koin.mp.KoinPlatform

/** `initKoin` for Swift, which sees neither Kotlin default arguments nor the Koin DSL. */
fun startSharedCode(isDebug: Boolean) = initKoin(AppConfig(isDebug = isDebug))

/**
 * Owns the ViewModels of one SwiftUI screen, as a navigation entry does on Android.
 * The screen calls [clear] when it goes away, which cancels every `viewModelScope`.
 *
 * Functions with concrete types are here because Swift cannot call Koin's `inline reified` ones.
 */
class ScreenViewModels {

    private val store = ViewModelStore()

    fun repoList(query: String): RepoListViewModel = retained {
        KoinPlatform.getKoin().get { parametersOf(query) }
    }

    fun repoDetail(owner: String, name: String): RepoDetailViewModel = retained {
        KoinPlatform.getKoin().get { parametersOf(owner, name) }
    }

    fun clear() = store.clear()

    /** Creates the ViewModel on the first call and returns the same instance afterwards. */
    private inline fun <reified T : ViewModel> retained(crossinline create: () -> T): T =
        ViewModelProvider.create(
            store = store,
            factory = viewModelFactory { initializer { create() } },
        )[T::class]
}

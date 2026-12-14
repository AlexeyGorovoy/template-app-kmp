package eu.alexxdev.template.feature.repodetail.ui

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import eu.alexxdev.template.feature.repodetail.api.RepoDetailKey
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf


fun EntryProviderScope<NavKey>.repoDetailEntry(
    onBack: () -> Unit,
) {
    entry<RepoDetailKey> { key ->
        RepoDetailScreen(
            // Koin matches these by position: owner first, then name.
            viewModel = koinViewModel { parametersOf(key.owner, key.name) },
            onBack = onBack,
        )
    }
}

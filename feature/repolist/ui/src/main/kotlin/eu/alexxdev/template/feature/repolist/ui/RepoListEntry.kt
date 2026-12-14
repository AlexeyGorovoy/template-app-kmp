package eu.alexxdev.template.feature.repolist.ui

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import eu.alexxdev.template.feature.repolist.api.RepoListKey
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf


fun EntryProviderScope<NavKey>.repoListEntry(
    onRepoClick: (owner: String, name: String) -> Unit,
) {
    entry<RepoListKey> { key ->
        RepoListScreen(
            viewModel = koinViewModel { parametersOf(key.query) },
            onRepoClick = onRepoClick,
        )
    }
}

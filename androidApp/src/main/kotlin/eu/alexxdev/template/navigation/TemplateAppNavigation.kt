package eu.alexxdev.template.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import eu.alexxdev.template.feature.repodetail.api.RepoDetailKey
import eu.alexxdev.template.feature.repodetail.ui.repoDetailEntry
import eu.alexxdev.template.feature.repolist.api.RepoListKey
import eu.alexxdev.template.feature.repolist.ui.repoListEntry


private const val DEFAULT_SEARCH_QUERY = "KMP"

@Composable
fun TemplateAppNavigation(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(
        RepoListKey(DEFAULT_SEARCH_QUERY)
    )

    fun goBack() {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = ::goBack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            repoListEntry(
                onRepoClick = { owner, name ->
                    backStack.add(RepoDetailKey(owner, name))
                },
            )
            repoDetailEntry(
                onBack = ::goBack,
            )
        },
    )
}

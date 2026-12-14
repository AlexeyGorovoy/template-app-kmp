package eu.alexxdev.template.feature.repolist.logic.presentation

import eu.alexxdev.template.feature.repolist.logic.domain.RepoSummary


data class RepoListState(
    val repos: List<RepoSummary> = emptyList(),
    val isRefreshing: Boolean = false,
    val refreshFailed: Boolean = false,
)

sealed interface RepoListIntent {

    data object Refresh : RepoListIntent

    data object ErrorShown : RepoListIntent
}

internal sealed interface RepoListChange {

    data class ReposLoaded(
        val repos: List<RepoSummary>,
    ) : RepoListChange

    data object RefreshStarted : RepoListChange

    data object RefreshSucceeded : RepoListChange

    data object RefreshFailed : RepoListChange

    data object ErrorShown : RepoListChange
}

internal fun reduce(state: RepoListState, change: RepoListChange): RepoListState {
    return when (change) {

        is RepoListChange.ReposLoaded -> {
            state.copy(
                repos = change.repos,
            )
        }

        RepoListChange.RefreshStarted -> {
            state.copy(
                isRefreshing = true,
                refreshFailed = false,
            )
        }

        RepoListChange.RefreshSucceeded -> {
            state.copy(
                isRefreshing = false,
            )
        }

        RepoListChange.RefreshFailed -> {
            state.copy(
                isRefreshing = false,
                refreshFailed = true,
            )
        }

        RepoListChange.ErrorShown -> {
            state.copy(
                refreshFailed = false,
            )
        }

    }
}

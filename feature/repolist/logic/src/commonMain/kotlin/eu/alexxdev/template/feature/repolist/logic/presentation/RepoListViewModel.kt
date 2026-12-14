package eu.alexxdev.template.feature.repolist.logic.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import eu.alexxdev.template.feature.repolist.logic.domain.ObserveReposByStarsUseCase
import eu.alexxdev.template.feature.repolist.logic.domain.RepoListRepository
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RepoListViewModel internal constructor(
    private val query: String,
    observeReposByStars: ObserveReposByStarsUseCase,
    private val repository: RepoListRepository,
) : ViewModel() {

    val state: StateFlow<RepoListState>
        field = MutableStateFlow(RepoListState())

    init {
        observeReposByStars()
            .onEach { repos -> apply(RepoListChange.ReposLoaded(repos)) }
            .launchIn(viewModelScope)

        onIntent(RepoListIntent.Refresh)
    }

    fun onIntent(intent: RepoListIntent) {
        /**
         * If the new state can be computed from the current state and the input alone, apply a Change.
         * If work has to happen first, call a function that applies Changes as facts become known.
         * */
        when (intent) {
            RepoListIntent.Refresh -> refresh()
            RepoListIntent.ErrorShown -> apply(RepoListChange.ErrorShown)
        }
    }

    private fun refresh() {
        if (state.value.isRefreshing) return

        apply(RepoListChange.RefreshStarted)

        viewModelScope.launch {
            try {
                repository.refresh(query)
                apply(RepoListChange.RefreshSucceeded)
            } catch (e: Exception) {
                ensureActive()  // rethrows CancellationException if this coroutine is cancelled
                onRefreshFailed(e)
            }
        }
    }

    private fun onRefreshFailed(cause: Exception) {
        Logger.w(cause) { "Refreshing repositories failed" }
        apply(RepoListChange.RefreshFailed)
    }

    private fun apply(change: RepoListChange) {
        state.update { current -> reduce(current, change) }
    }
}

package eu.alexxdev.template.feature.repodetail.logic.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetailRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


class RepoDetailViewModel internal constructor(
    private val owner: String,
    private val name: String,
    private val repository: RepoDetailRepository,
) : ViewModel() {

    val uiState: StateFlow<RepoDetailUiState>
        field = MutableStateFlow<RepoDetailUiState>(RepoDetailUiState.Loading)

    private val _events: Channel<RepoDetailEvent> = Channel(Channel.BUFFERED)
    val events: Flow<RepoDetailEvent> = _events.receiveAsFlow()

    private var languageClickCount = 0

    init {
        load()
    }

    fun retry() = load()

    private fun load() {
        uiState.value = RepoDetailUiState.Loading
        viewModelScope.launch {
            uiState.value = try {
                RepoDetailUiState.Content(repository.getRepo(owner, name))
            } catch (e: Exception) {
                ensureActive()  // rethrows CancellationException if this coroutine is cancelled
                onLoadFailed(e)
            }
        }
    }

    private fun onLoadFailed(cause: Exception): RepoDetailUiState {
        Logger.w(cause) { "Loading $owner/$name failed" }
        return RepoDetailUiState.Error
    }

    fun onLanguageClicked(value: String) {
        val event = if (languageClickCount < MAX_LANGUAGE_CLICK_COUNT) {
            languageClickCount++
            RepoDetailEvent.Snackbar.Confirm(value)
        } else {
            RepoDetailEvent.Snackbar.StopClicking
        }

        _events.trySend(event)
    }

    private companion object {
        private const val MAX_LANGUAGE_CLICK_COUNT = 3
    }
}

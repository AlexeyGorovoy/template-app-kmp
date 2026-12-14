package eu.alexxdev.template.feature.repolist.logic.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Just an example, we obviously do not need it for this project. */
internal class ObserveReposByStarsUseCase(
    private val repository: RepoListRepository,
) {
    operator fun invoke(): Flow<List<RepoSummary>> =
        repository.observeRepos().map { repos -> repos.sortedByDescending(RepoSummary::stars) }
}

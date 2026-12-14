package eu.alexxdev.template.feature.repolist.logic.domain

import kotlinx.coroutines.flow.Flow

internal interface RepoListRepository {

    fun observeRepos(): Flow<List<RepoSummary>>

    suspend fun refresh(query: String)

}

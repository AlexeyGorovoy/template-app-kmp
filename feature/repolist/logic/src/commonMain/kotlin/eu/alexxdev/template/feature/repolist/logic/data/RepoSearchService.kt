package eu.alexxdev.template.feature.repolist.logic.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

internal interface RepoSearchService {

    suspend fun searchRepositories(query: String): RepoSearchResponseDto

}

internal class KtorRepoSearchService(
    private val client: HttpClient,
) : RepoSearchService {

    override suspend fun searchRepositories(query: String): RepoSearchResponseDto =
        client.get("search/repositories") { parameter("q", query) }.body()

}

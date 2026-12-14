package eu.alexxdev.template.feature.repodetail.logic.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.appendPathSegments

internal interface RepoDetailService {

    suspend fun getRepository(owner: String, repo: String): RepoDetailDto

}

internal class KtorRepoDetailService(
    private val client: HttpClient,
) : RepoDetailService {

    override suspend fun getRepository(owner: String, repo: String): RepoDetailDto =
        client.get {
            url { appendPathSegments(listOf("repos", owner, repo), encodeSlash = true) }
        }.body()

}

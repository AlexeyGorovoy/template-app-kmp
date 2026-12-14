package eu.alexxdev.template.feature.repodetail.logic.domain

internal interface RepoDetailRepository {

    suspend fun getRepo(owner: String, name: String): RepoDetail

}

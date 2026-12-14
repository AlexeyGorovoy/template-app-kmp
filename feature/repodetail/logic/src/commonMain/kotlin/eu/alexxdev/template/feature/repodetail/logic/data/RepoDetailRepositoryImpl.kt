package eu.alexxdev.template.feature.repodetail.logic.data

import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetail
import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetailRepository

internal class RepoDetailRepositoryImpl(
    private val service: RepoDetailService,
) : RepoDetailRepository {

    override suspend fun getRepo(owner: String, name: String): RepoDetail {
        return service.getRepository(owner, name).toDomain()
    }

}

package eu.alexxdev.template.feature.repolist.logic.domain


data class RepoSummary(
    val id: Long,
    val owner: String,
    val name: String,
    val description: String?,
    val stars: Int,
    val avatarUrl: String,
)

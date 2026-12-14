package eu.alexxdev.template.feature.repodetail.logic.domain


data class RepoDetail(
    val owner: String,
    val name: String,
    val description: String?,
    val stars: Int,
    val forks: Int,
    val openIssues: Int,
    val language: String?,
    val avatarUrl: String,
)

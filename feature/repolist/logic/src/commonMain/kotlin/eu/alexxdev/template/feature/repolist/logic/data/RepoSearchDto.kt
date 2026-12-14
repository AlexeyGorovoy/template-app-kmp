package eu.alexxdev.template.feature.repolist.logic.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class RepoSearchResponseDto(
    val items: List<RepoSummaryDto>,
)

@Serializable
internal data class RepoSummaryDto(
    val id: Long,
    val name: String,
    val owner: OwnerDto,
    val description: String? = null,
    @SerialName("stargazers_count")
    val stars: Int,
)

@Serializable
internal data class OwnerDto(
    val login: String,
    @SerialName("avatar_url")
    val avatarUrl: String,
)
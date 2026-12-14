package eu.alexxdev.template.feature.repolist.logic.data

import eu.alexxdev.template.core.database.RepoEntity
import eu.alexxdev.template.feature.repolist.logic.domain.RepoSummary

internal fun RepoSummaryDto.toEntity() = RepoEntity(
    id = id,
    owner = owner.login,
    name = name,
    description = description,
    stars = stars,
    avatarUrl = owner.avatarUrl,
)

internal fun RepoEntity.toDomain() = RepoSummary(
    id = id,
    owner = owner,
    name = name,
    description = description,
    stars = stars,
    avatarUrl = avatarUrl,
)

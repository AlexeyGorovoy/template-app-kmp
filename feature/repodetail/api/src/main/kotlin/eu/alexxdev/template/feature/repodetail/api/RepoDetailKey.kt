package eu.alexxdev.template.feature.repodetail.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class RepoDetailKey(
    val owner: String,
    val name: String,
) : NavKey

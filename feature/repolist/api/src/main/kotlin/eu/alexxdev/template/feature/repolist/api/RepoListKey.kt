package eu.alexxdev.template.feature.repolist.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


@Serializable
data class RepoListKey(
    val query: String,
) : NavKey

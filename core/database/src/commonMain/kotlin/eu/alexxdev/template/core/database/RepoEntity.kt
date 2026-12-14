package eu.alexxdev.template.core.database

import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity(tableName = "repos")
data class RepoEntity(
    @PrimaryKey val id: Long,
    val owner: String,
    val name: String,
    val description: String?,
    val stars: Int,
    val avatarUrl: String,
)

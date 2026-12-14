package eu.alexxdev.template.shared

import eu.alexxdev.template.core.common.AppConfig
import eu.alexxdev.template.core.database.RepoDao
import eu.alexxdev.template.core.database.RepoEntity
import eu.alexxdev.template.core.testing.runMainTest
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailUiState
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailViewModel
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListViewModel
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.headersOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import org.koin.core.parameter.parametersOf
import org.koin.dsl.koinApplication
import org.koin.dsl.module

/**
 * Koin finds a missing dependency only at runtime, unlike Hilt. This test resolves every
 * ViewModel from the real modules, so a broken graph fails here instead of on a device.
 * Only the platform edges, the network engine and the database, are replaced.
 */
class SharedModulesTest {

    private val koin = koinApplication {
        modules(sharedModules(AppConfig(isDebug = true)))
        modules(
            module {
                single<HttpClientEngine> { fakeGitHub() }
                single<RepoDao> { FakeRepoDao() }
            },
        )
    }.koin

    @Test
    fun `list view model loads repositories through the whole graph`() = runMainTest {
        val viewModel = koin.get<RepoListViewModel> { parametersOf("android") }

        val state = viewModel.state.first { it.repos.isNotEmpty() }

        assertEquals(listOf("nowinandroid"), state.repos.map { it.name })
    }

    @Test
    fun `detail view model receives owner and name in the right order`() = runMainTest {
        val viewModel = koin.get<RepoDetailViewModel> { parametersOf("android", "nowinandroid") }

        val state = viewModel.uiState.first { it is RepoDetailUiState.Content }

        assertEquals("nowinandroid", (state as RepoDetailUiState.Content).repo.name)
    }
}

private const val REPO_JSON = """
    {
        "id": 1,
        "name": "nowinandroid",
        "owner": { "login": "android", "avatar_url": "" },
        "stargazers_count": 18000,
        "forks_count": 3400,
        "open_issues_count": 120,
        "a_field_the_app_does_not_know": true
    }
"""

private fun fakeGitHub() = MockEngine { request ->
    val body = when (val path = request.url.encodedPath) {
        "/search/repositories" -> """{ "items": [$REPO_JSON] }"""
        "/repos/android/nowinandroid" -> REPO_JSON
        else -> error("Unexpected request: $path")
    }
    respond(body, headers = headersOf(HttpHeaders.ContentType, "application/json"))
}

private class FakeRepoDao : RepoDao {

    private val table = MutableStateFlow<List<RepoEntity>>(emptyList())

    override fun observeAll(): Flow<List<RepoEntity>> = table

    override suspend fun insertAll(repos: List<RepoEntity>) = table.update { it + repos }

    override suspend fun deleteAll() {
        table.value = emptyList()
    }
}

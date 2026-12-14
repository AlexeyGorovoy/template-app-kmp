package eu.alexxdev.template.feature.repolist.logic.data

import app.cash.turbine.test
import eu.alexxdev.template.core.database.RepoDao
import eu.alexxdev.template.core.database.RepoEntity
import eu.alexxdev.template.feature.repolist.logic.domain.RepoSummary
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest

class RepoListRepositoryImplTest {

    private val service = FakeRepoSearchService()
    private val repoDao = FakeRepoDao()

    private fun TestScope.repository() = RepoListRepositoryImpl(
        service = service,
        repoDao = repoDao,
        ioDispatcher = StandardTestDispatcher(testScheduler),
    )

    @Test
    fun `refresh searches for android and exposes the mapped result`() = runTest {
        service.items = listOf(
            RepoSummaryDto(
                id = 7,
                name = "nowinandroid",
                owner = OwnerDto(
                    login = "android",
                    avatarUrl = "https://example.com/a.png",
                ),
                description = "A sample app",
                stars = 18_000,
            ),
        )
        val repository = repository()

        repository.refresh(QUERY)

        val expected = listOf(
            RepoSummary(
                id = 7,
                owner = "android",
                name = "nowinandroid",
                description = "A sample app",
                stars = 18_000,
                avatarUrl = "https://example.com/a.png",
            ),
        )

        val actual = repository.observeRepos().first()

        assertEquals(expected, actual)
        assertEquals(listOf(QUERY), service.queries)
    }

    @Test
    fun `observers get the cached list first then the refreshed one in its place`() = runTest {
        repoDao.insertAll(listOf(repoEntity(id = 1)))
        service.items = listOf(repoDto(id = 2))
        val repository = repository()

        repository.observeRepos().test {
            assertEquals(listOf(1L), awaitItem().map(RepoSummary::id))

            repository.refresh(QUERY)

            assertEquals(listOf(2L), expectMostRecentItem().map(RepoSummary::id))
        }
    }

    @Test
    fun `observing alone does not call the network`() = runTest {
        repository().observeRepos().first()

        assertTrue(service.queries.isEmpty())
    }

    @Test
    fun `failed refresh throws and keeps the cached list`() = runTest {
        repoDao.insertAll(listOf(repoEntity(id = 1)))
        service.failure = Exception("No connection")
        val repository = repository()

        val failure = try {
            repository.refresh(QUERY)
            null
        } catch (e: Exception) {
            e
        }

        val expected = listOf(1L)
        val actual = repository.observeRepos()
            .first()
            .map(RepoSummary::id)

        assertEquals(expected, actual)
        assertNotNull(failure)
    }

    private companion object {
        private const val QUERY = "test_query"
    }
}

private class FakeRepoSearchService : RepoSearchService {

    var items: List<RepoSummaryDto> = emptyList()

    var failure: Exception? = null

    val queries = mutableListOf<String>()

    override suspend fun searchRepositories(query: String): RepoSearchResponseDto {
        queries += query
        failure?.let { throw it }
        return RepoSearchResponseDto(items)
    }
}

/** In-memory table. `replaceAll` is inherited from [RepoDao], so its real body runs here. */
private class FakeRepoDao : RepoDao {

    private val table = MutableStateFlow<List<RepoEntity>>(emptyList())

    override fun observeAll(): Flow<List<RepoEntity>> = table

    override suspend fun insertAll(repos: List<RepoEntity>) = table.update { it + repos }

    override suspend fun deleteAll() {
        table.value = emptyList()
    }
}

private fun repoDto(id: Long) = RepoSummaryDto(
    id = id,
    name = "repo$id",
    owner = OwnerDto(login = "owner$id", avatarUrl = ""),
    stars = 0,
)

private fun repoEntity(id: Long) = RepoEntity(
    id = id,
    owner = "owner$id",
    name = "repo$id",
    description = null,
    stars = 0,
    avatarUrl = "",
)

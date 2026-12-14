package eu.alexxdev.template.feature.repolist.logic.presentation

import app.cash.turbine.test
import eu.alexxdev.template.core.testing.runMainTest
import eu.alexxdev.template.feature.repolist.logic.FakeRepoListRepository
import eu.alexxdev.template.feature.repolist.logic.domain.ObserveReposByStarsUseCase
import eu.alexxdev.template.feature.repolist.logic.repoSummary
import kotlin.test.Test
import kotlin.test.assertEquals

class RepoListViewModelTest {

    private val lessStarred = repoSummary(id = 1, stars = 10)
    private val moreStarred = repoSummary(id = 2, stars = 500)

    private val query = "test_query"

    private fun viewModel(repository: FakeRepoListRepository) =
        RepoListViewModel(
            query = query,
            observeReposByStars = ObserveReposByStarsUseCase(repository),
            repository = repository,
        )

    @Test
    fun `loads repositories on start most starred first`() = runMainTest {
        val repository = FakeRepoListRepository().apply {
            remote = listOf(lessStarred, moreStarred)
        }

        viewModel(repository).state.test {
            val expectedState = RepoListState(
                repos = listOf(moreStarred, lessStarred)
            )
            val actualState = awaitItem()

            assertEquals(expectedState, actualState)
        }
    }

    @Test
    fun `failed refresh keeps cached repositories and reports the error once`() = runMainTest {
        val repository = FakeRepoListRepository(
            cached = listOf(lessStarred),
        ).apply {
            failRefresh = true
        }

        val viewModel = viewModel(repository)

        viewModel.state.test {
            val expectedErrorState = RepoListState(
                repos = listOf(lessStarred),
                refreshFailed = true,
            )
            val actualStateOne = awaitItem()
            assertEquals(expectedErrorState, actualStateOne)

            viewModel.onIntent(RepoListIntent.ErrorShown)

            val expectedState = RepoListState(
                repos = listOf(lessStarred),
            )
            val actualState = awaitItem()
            assertEquals(expectedState, actualState)
        }
    }

    @Test
    fun `refresh intent replaces the list with the latest repositories`() = runMainTest {
        val repository = FakeRepoListRepository(cached = listOf(lessStarred))
        val viewModel = viewModel(repository)

        viewModel.state.test {
            val expectedCachedState = RepoListState(
                repos = listOf(lessStarred)
            )
            val actualCachedState = awaitItem()
            assertEquals(expectedCachedState, actualCachedState)

            repository.remote = listOf(moreStarred)
            viewModel.onIntent(RepoListIntent.Refresh)

            val expectedRefreshedState = RepoListState(
                repos = listOf(moreStarred),
            )
            val actualRefreshedState = expectMostRecentItem()
            assertEquals(expectedRefreshedState, actualRefreshedState)
        }
    }

    @Test
    fun `refreshes with the query from the route key on start and on refresh intent`() = runMainTest {
        val repository = FakeRepoListRepository()

        val viewModel = viewModel(repository)
        assertEquals(listOf(query), repository.refreshedQueries)

        viewModel.onIntent(RepoListIntent.Refresh)
        assertEquals(listOf(query, query), repository.refreshedQueries)
    }
}

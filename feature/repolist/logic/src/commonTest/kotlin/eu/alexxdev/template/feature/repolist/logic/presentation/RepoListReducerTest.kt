package eu.alexxdev.template.feature.repolist.logic.presentation

import eu.alexxdev.template.feature.repolist.logic.repoSummary
import kotlin.test.Test
import kotlin.test.assertEquals

class RepoListReducerTest {

    private val oldRepo = repoSummary(id = 1, stars = 10)
    private val newRepo = repoSummary(id = 2, stars = 500)

    @Test
    fun `loaded repositories replace the old ones and leave the refresh status alone`() {
        val state = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = true,
            refreshFailed = true,
        )

        val expected = state.copy(repos = listOf(newRepo))

        val change = RepoListChange.ReposLoaded(listOf(newRepo))
        val actual = reduce(state, change)

        assertEquals(expected, actual)
    }

    @Test
    fun `starting a refresh clears the previous error and keeps repositories`() {
        val state = RepoListState(
            repos = listOf(oldRepo),
            refreshFailed = true,
        )

        val expected = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = true,
            refreshFailed = false,
        )

        val actual = reduce(state, RepoListChange.RefreshStarted)

        assertEquals(expected, actual)
    }

    @Test
    fun `successful refresh stops refreshing and keeps repositories`() {
        val state = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = true,
        )

        val expected = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = false,
        )

        val actual = reduce(state, RepoListChange.RefreshSucceeded)

        assertEquals(expected, actual)
    }

    @Test
    fun `failed refresh stops refreshing reports the error and keeps repositories`() {
        val state = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = true,
        )

        val expected = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = false,
            refreshFailed = true,
        )

        val actual = reduce(state, RepoListChange.RefreshFailed)

        assertEquals(expected, actual)
    }

    @Test
    fun `shown error is cleared and everything else is kept`() {
        val state = RepoListState(
            repos = listOf(oldRepo),
            isRefreshing = true,
            refreshFailed = true,
        )

        val expected = state.copy(refreshFailed = false)

        val actual = reduce(state, RepoListChange.ErrorShown)

        assertEquals(expected, actual)
    }
}

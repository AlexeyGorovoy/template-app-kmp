package eu.alexxdev.template.feature.repolist.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import eu.alexxdev.template.core.designsystem.component.ErrorState
import eu.alexxdev.template.core.designsystem.component.LoadingState
import eu.alexxdev.template.core.designsystem.theme.TemplateAppTheme
import eu.alexxdev.template.feature.repolist.logic.domain.RepoSummary
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListIntent
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListState
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListViewModel


@Composable
fun RepoListScreen(
    onRepoClick: (owner: String, name: String) -> Unit,
    viewModel: RepoListViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RepoListContent(
        state = state,
        onIntent = viewModel::onIntent,
        onRepoClick = onRepoClick,
    )
}

@Composable
fun RepoListContent(
    state: RepoListState,
    onIntent: (RepoListIntent) -> Unit,
    onRepoClick: (owner: String, name: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val refreshFailedMessage = stringResource(R.string.repolist_refresh_failed)
    val showRefreshError = state.refreshFailed && state.repos.isNotEmpty()

    LaunchedEffect(showRefreshError) {
        if (showRefreshError) {
            snackbarHostState.showSnackbar(refreshFailedMessage)
            onIntent(RepoListIntent.ErrorShown)
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.repolist_title))
                }
            )
        },
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when {
            state.repos.isNotEmpty() -> PullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = { onIntent(RepoListIntent.Refresh) },
                modifier = contentModifier,
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(
                        items = state.repos,
                        key = RepoSummary::id,
                    ) { repo ->
                        RepoRow(
                            repo = repo,
                            onClick = {
                                onRepoClick(repo.owner, repo.name)
                            },
                        )
                        HorizontalDivider()
                    }
                }
            }

            state.refreshFailed -> ErrorState(
                message = stringResource(R.string.repolist_load_failed),
                onRetry = { onIntent(RepoListIntent.Refresh) },
                modifier = contentModifier,
            )

            state.isRefreshing -> LoadingState(modifier = contentModifier)

            else -> Box(
                modifier = contentModifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.repolist_empty),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

@Composable
private fun RepoRow(
    repo: RepoSummary,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = repo.avatarUrl,
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
        )
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "${repo.owner}/${repo.name}",
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            repo.description?.let { description ->
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Text(
                text = stringResource(R.string.repolist_stars, repo.stars),
                style = MaterialTheme.typography.labelMedium,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoListContentPreview() {
    TemplateAppTheme {
        RepoListContent(
            state = RepoListState(
                repos = listOf(
                    RepoSummary(
                        1,
                        "android",
                        "nowinandroid",
                        "A fully functional Android app built with Kotlin and Jetpack Compose",
                        18_000,
                        ""
                    ),
                    RepoSummary(2, "android", "architecture-samples", null, 44_000, ""),
                ),
            ),
            onIntent = {},
            onRepoClick = { _, _ -> },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoListContentErrorPreview() {
    TemplateAppTheme {
        RepoListContent(
            state = RepoListState(refreshFailed = true),
            onIntent = {},
            onRepoClick = { _, _ -> },
        )
    }
}

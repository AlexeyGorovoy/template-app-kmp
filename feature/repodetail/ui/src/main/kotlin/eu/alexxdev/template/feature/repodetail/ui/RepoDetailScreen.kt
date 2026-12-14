package eu.alexxdev.template.feature.repodetail.ui

import android.content.res.Resources
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import coil3.compose.AsyncImage
import eu.alexxdev.template.core.designsystem.component.ErrorState
import eu.alexxdev.template.core.designsystem.component.LoadingState
import eu.alexxdev.template.core.designsystem.theme.TemplateAppTheme
import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetail
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailEvent
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailUiState
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailViewModel
import kotlinx.coroutines.flow.collectLatest


@Composable
fun RepoDetailScreen(
    viewModel: RepoDetailViewModel,
    onBack: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val resources = LocalResources.current

    UiEventsHandler(
        viewModel,
        onSnackbar = {
            showSnackbar(resources, snackbarHostState, it)
        },
    )

    RepoDetailContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBack = onBack,
        onRetry = viewModel::retry,
        onLanguageClicked = viewModel::onLanguageClicked,
    )
}

@Composable
private fun UiEventsHandler(
    viewModel: RepoDetailViewModel,
    onSnackbar: suspend (RepoDetailEvent.Snackbar) -> Unit,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnSnackbar by rememberUpdatedState(onSnackbar)

    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.events.collectLatest { event ->
                when(event) {
                    is RepoDetailEvent.Snackbar -> currentOnSnackbar(event)
                }
            }
        }
    }
}

private suspend fun showSnackbar(
    resources: Resources,
    snackbarHostState: SnackbarHostState,
    snackbar: RepoDetailEvent.Snackbar,
) {
    val message = when(snackbar) {
        is RepoDetailEvent.Snackbar.Confirm -> {
            resources.getString(R.string.repodetail_snackbar_confirm, snackbar.value)
        }
        RepoDetailEvent.Snackbar.StopClicking -> {
            resources.getString(R.string.repodetail_snackbar_stop_clicking)
        }
    }
    snackbarHostState.showSnackbar(message, withDismissAction = true)
}

@Composable
fun RepoDetailContent(
    uiState: RepoDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onLanguageClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.repodetail_title))
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text(stringResource(R.string.repodetail_back))
                    }
                },
            )
        },
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (uiState) {
            RepoDetailUiState.Loading -> {
                LoadingState(modifier = contentModifier)
            }

            RepoDetailUiState.Error -> {
                ErrorState(
                    message = stringResource(R.string.repodetail_load_failed),
                    onRetry = onRetry,
                    modifier = contentModifier,
                )
            }

            is RepoDetailUiState.Content -> {
                RepoDetailBody(
                    repo = uiState.repo,
                    modifier = contentModifier,
                    onLanguageClicked = onLanguageClicked,
                )
            }
        }
    }
}

@Composable
private fun RepoDetailBody(
    repo: RepoDetail,
    onLanguageClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        RepoDetailHeader(
            repo = repo,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        StatRow(
            label = stringResource(R.string.repodetail_stars),
            value = repo.stars.toString(),
        )
        StatRow(
            label = stringResource(R.string.repodetail_forks),
            value = repo.forks.toString(),
        )
        StatRow(
            label = stringResource(R.string.repodetail_open_issues),
            value = repo.openIssues.toString(),
        )
        repo.language?.let { language ->
            StatRow(
                label = stringResource(R.string.repodetail_language),
                value = language,
                Modifier.clickable {
                    onLanguageClicked(language)
                }
            )
        }
    }
}

@Composable
private fun RepoDetailHeader(
    repo: RepoDetail,
    modifier: Modifier = Modifier,
) = Column(modifier = modifier) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = repo.avatarUrl,
            contentDescription = null,
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape),
        )

        Text(
            text = "${repo.owner}/${repo.name}",
            style = MaterialTheme.typography.headlineSmall,
        )
    }

    Spacer(Modifier.height(16.dp))

    Text(
        text = repo.description ?: stringResource(R.string.repodetail_no_description),
        style = MaterialTheme.typography.bodyLarge,
    )

    Spacer(Modifier.height(16.dp))

    HorizontalDivider()
}

@Composable
private fun StatRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .padding(16.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoDetailContentPreview() {
    TemplateAppTheme {
        RepoDetailContent(
            uiState = RepoDetailUiState.Content(
                RepoDetail(
                    owner = "android",
                    name = "nowinandroid",
                    description = "A fully functional Android app built entirely with Kotlin and Jetpack Compose",
                    stars = 18_000,
                    forks = 3_400,
                    openIssues = 120,
                    language = "Kotlin",
                    avatarUrl = "",
                ),
            ),
            onBack = {},
            onRetry = {},
            onLanguageClicked = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoDetailContentErrorPreview() {
    TemplateAppTheme {
        RepoDetailContent(
            uiState = RepoDetailUiState.Error,
            onBack = {},
            onRetry = {},
            onLanguageClicked = {},
        )
    }
}

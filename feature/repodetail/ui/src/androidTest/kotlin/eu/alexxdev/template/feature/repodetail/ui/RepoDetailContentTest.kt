package eu.alexxdev.template.feature.repodetail.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import eu.alexxdev.template.core.designsystem.theme.TemplateAppTheme
import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetail
import eu.alexxdev.template.feature.repodetail.ui.RepoDetailContent
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailUiState
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RepoDetailContentTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun content_showsRepositoryDetails() {
        val repo = RepoDetail(
            owner = "android",
            name = "nowinandroid",
            description = "A sample repository",
            stars = 1234,
            forks = 56,
            openIssues = 7,
            language = "Kotlin",
            avatarUrl = "",
        )

        composeRule.setContent {
            TemplateAppTheme {
                RepoDetailContent(
                    uiState = RepoDetailUiState.Content(repo),
                    onBack = {},
                    onRetry = {},
                    onLanguageClicked = {},
                )
            }
        }

        composeRule.onNodeWithText("android/nowinandroid").assertIsDisplayed()
        composeRule.onNodeWithText("A sample repository").assertIsDisplayed()
        composeRule.onNodeWithText("1234").assertIsDisplayed()
        composeRule.onNodeWithText("Kotlin").assertIsDisplayed()
    }

    @Test
    fun error_retryButtonCallsOnRetry() {
        var retried = false

        composeRule.setContent {
            TemplateAppTheme {
                RepoDetailContent(
                    uiState = RepoDetailUiState.Error,
                    onBack = {},
                    onRetry = { retried = true },
                    onLanguageClicked = {},
                )
            }
        }

        composeRule.onNodeWithText("Retry").performClick()
        assertTrue(retried)
    }
}

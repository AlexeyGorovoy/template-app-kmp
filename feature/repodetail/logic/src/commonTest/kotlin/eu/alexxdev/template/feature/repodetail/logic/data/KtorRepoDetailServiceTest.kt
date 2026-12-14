package eu.alexxdev.template.feature.repodetail.logic.data

import eu.alexxdev.template.core.network.createHttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.headersOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.test.runTest

class KtorRepoDetailServiceTest {

    @Test
    fun `puts owner and name into the path with each one encoded`() = runTest {
        val engine = MockEngine {
            respond(
                content = """
                    {"name":"n","owner":{"login":"o","avatar_url":"a"},
                    "stargazers_count":1,"forks_count":2,"open_issues_count":3}
                """,
                headers = headersOf(HttpHeaders.ContentType, "application/json"),
            )
        }
        val service = KtorRepoDetailService(createHttpClient(engine, enableLogging = false))

        val response = service.getRepository("android", "a/b")

        assertEquals(3, response.openIssues)
        assertEquals("/repos/android/a%2Fb", engine.requestHistory.single().url.encodedPath)
    }
}

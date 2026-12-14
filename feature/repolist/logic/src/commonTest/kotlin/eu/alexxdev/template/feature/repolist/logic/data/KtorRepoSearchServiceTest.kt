package eu.alexxdev.template.feature.repolist.logic.data

import eu.alexxdev.template.core.network.createHttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.respondError
import io.ktor.client.plugins.ClientRequestException
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlinx.coroutines.test.runTest

class KtorRepoSearchServiceTest {

    @Test
    fun `sends the query and parses the response`() = runTest {
        val engine = MockEngine {
            respond(
                content = """{"items":[{"id":7,"name":"n","owner":{"login":"o","avatar_url":"a"},"stargazers_count":5}]}""",
                headers = headersOf(HttpHeaders.ContentType, "application/json"),
            )
        }

        val response = service(engine).searchRepositories("kotlin multiplatform")

        val expected = RepoSummaryDto(id = 7, name = "n", owner = OwnerDto("o", "a"), stars = 5)
        assertEquals(listOf(expected), response.items)

        val url = engine.requestHistory.single().url
        assertEquals("api.github.com", url.host)
        assertEquals("/search/repositories", url.encodedPath)
        assertEquals("kotlin multiplatform", url.parameters["q"])
    }

    @Test
    fun `an HTTP error is thrown as an exception`() = runTest {
        val engine = MockEngine { respondError(HttpStatusCode.Forbidden) }

        assertFailsWith<ClientRequestException> {
            service(engine).searchRepositories("android")
        }
    }

    private fun service(engine: MockEngine) =
        KtorRepoSearchService(createHttpClient(engine, enableLogging = false))
}

package eu.alexxdev.template.core.network

import co.touchlab.kermit.Logger as Kermit
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private const val BASE_URL = "https://api.github.com/"

fun createHttpClient(
    engine: HttpClientEngine,
    enableLogging: Boolean,
): HttpClient = HttpClient(engine) {

    // Force Ktor to treats 4xx and 5xx as errors instead of normal response (default)
    expectSuccess = true

    defaultRequest {
        url(BASE_URL)
        header(HttpHeaders.Accept, "application/vnd.github+json")
    }

    install(ContentNegotiation) {
        json(
            Json {
                // DTOs declare only the fields the app uses.
                ignoreUnknownKeys = true
            },
        )
    }

    if (enableLogging) {
        install(Logging) {
            level = LogLevel.INFO
            logger = object : Logger {
                override fun log(message: String) = Kermit.withTag("Ktor").d(message)
            }
        }
    }
}

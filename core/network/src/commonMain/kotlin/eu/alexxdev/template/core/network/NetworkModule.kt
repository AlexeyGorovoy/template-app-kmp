package eu.alexxdev.template.core.network

import eu.alexxdev.template.core.common.AppConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.Module
import org.koin.dsl.module


internal expect fun createHttpClientEngine(): HttpClientEngine

val networkModule: Module = module {
    single<HttpClientEngine> { createHttpClientEngine() }
    single<HttpClient> {
        createHttpClient(
            engine = get(),
            enableLogging = get<AppConfig>().isDebug,
        )
    }
}

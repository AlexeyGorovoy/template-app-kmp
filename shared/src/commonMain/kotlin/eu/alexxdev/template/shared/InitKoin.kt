package eu.alexxdev.template.shared

import co.touchlab.kermit.Logger
import eu.alexxdev.template.core.common.AppConfig
import eu.alexxdev.template.core.common.dispatchers.dispatchersModule
import eu.alexxdev.template.core.database.databaseModule
import eu.alexxdev.template.core.network.networkModule
import eu.alexxdev.template.feature.repodetail.logic.di.repoDetailModule
import eu.alexxdev.template.feature.repolist.logic.di.repoListModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module


fun initKoin(
    config: AppConfig,
    platformDeclaration: KoinAppDeclaration = {},
) {
    if (!config.isDebug) {
        Logger.setLogWriters(emptyList())
    }
    startKoin {
        platformDeclaration()
        modules(sharedModules(config))
    }
}

internal fun sharedModules(config: AppConfig): List<Module> = listOf(
    module { single { config } },
    dispatchersModule,
    networkModule,
    databaseModule,
    repoListModule,
    repoDetailModule,
)

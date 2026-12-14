package eu.alexxdev.template.core.database

import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import eu.alexxdev.template.core.common.dispatchers.AppDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import org.koin.core.module.Module
import org.koin.core.scope.Scope
import org.koin.dsl.module

internal const val DATABASE_NAME = "template.db"


internal expect fun Scope.databaseBuilder(): RoomDatabase.Builder<TemplateDatabase>

val databaseModule: Module = module {
    single<TemplateDatabase> {
        databaseBuilder()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(get<CoroutineDispatcher>(AppDispatcher.IO.qualifier))
            .build()
    }
    single<RepoDao> { get<TemplateDatabase>().repoDao() }
}

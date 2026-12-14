package eu.alexxdev.template.core.common.dispatchers

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

enum class AppDispatcher {
    Default,
    IO;

    val qualifier = named(name)
}

val dispatchersModule: Module = module {
    single<CoroutineDispatcher>(AppDispatcher.Default.qualifier) { Dispatchers.Default }
    single<CoroutineDispatcher>(AppDispatcher.IO.qualifier) { Dispatchers.IO }
}

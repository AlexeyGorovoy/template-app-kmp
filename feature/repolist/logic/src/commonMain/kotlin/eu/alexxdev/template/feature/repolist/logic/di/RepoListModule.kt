package eu.alexxdev.template.feature.repolist.logic.di

import eu.alexxdev.template.core.common.dispatchers.AppDispatcher
import eu.alexxdev.template.feature.repolist.logic.data.KtorRepoSearchService
import eu.alexxdev.template.feature.repolist.logic.data.RepoListRepositoryImpl
import eu.alexxdev.template.feature.repolist.logic.data.RepoSearchService
import eu.alexxdev.template.feature.repolist.logic.domain.ObserveReposByStarsUseCase
import eu.alexxdev.template.feature.repolist.logic.domain.RepoListRepository
import eu.alexxdev.template.feature.repolist.logic.presentation.RepoListViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val repoListModule: Module = module {
    single<RepoSearchService> { KtorRepoSearchService(client = get()) }
    factory<RepoListRepository> {
        RepoListRepositoryImpl(
            service = get(),
            repoDao = get(),
            ioDispatcher = get(AppDispatcher.IO.qualifier),
        )
    }
    factory { ObserveReposByStarsUseCase(repository = get()) }
    viewModel { (query: String) ->
        RepoListViewModel(
            query = query,
            observeReposByStars = get(),
            repository = get(),
        )
    }
}

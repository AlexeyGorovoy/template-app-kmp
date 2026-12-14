package eu.alexxdev.template.feature.repodetail.logic.di

import eu.alexxdev.template.feature.repodetail.logic.data.KtorRepoDetailService
import eu.alexxdev.template.feature.repodetail.logic.data.RepoDetailRepositoryImpl
import eu.alexxdev.template.feature.repodetail.logic.data.RepoDetailService
import eu.alexxdev.template.feature.repodetail.logic.domain.RepoDetailRepository
import eu.alexxdev.template.feature.repodetail.logic.presentation.RepoDetailViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val repoDetailModule: Module = module {
    single<RepoDetailService> { KtorRepoDetailService(client = get()) }
    factory<RepoDetailRepository> { RepoDetailRepositoryImpl(service = get()) }
    viewModel { (owner: String, name: String) ->
        RepoDetailViewModel(
            owner = owner,
            name = name,
            repository = get(),
        )
    }
}

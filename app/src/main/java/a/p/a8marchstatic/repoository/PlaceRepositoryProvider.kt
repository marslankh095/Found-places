package a.p.a8marchstatic.repoository

import a.p.a8marchstatic.api.ApiInterface

object PlaceRepositoryProvider {
    fun provideSearchRepository(): PlaceRepository {
        return PlaceRepository(ApiInterface.create())
    }
}
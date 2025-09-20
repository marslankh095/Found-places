package a.p.a8marchstatic.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import a.p.a8marchstatic.api.ApiInterface
import a.p.a8marchstatic.repoository.PlaceRepository
import a.p.a8marchstatic.repoository.Result
import a.p.a8marchstatic.model.NearByResponse
import javax.inject.Inject

class PlacesRetrievalViewModel : ViewModel() {
    private var mService = PlaceRepository(ApiInterface.create())
    fun fetchLocations(lngLat: String): MutableLiveData<Result<NearByResponse>>? {
        return mService.loadLocations(lngLat)
    }
    @Inject
    fun init(repository: PlaceRepository) {
        this.mService = repository
    }
}
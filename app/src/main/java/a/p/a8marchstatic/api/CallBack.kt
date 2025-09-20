package a.p.a8marchstatic.api

import a.p.a8marchstatic.model.NearByResponse

interface CallBack {
    fun onResponse(nearbyPlace: NearByResponse)
}
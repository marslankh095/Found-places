package a.p.a8marchstatic

import a.p.a8marchstatic.viewmodel.PlacesRetrievalViewModel
import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.location.Location
import android.util.Log
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.OnSuccessListener

import a.p.a8marchstatic.repoository.Result



class MainActivity : AppCompatActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        checkPermission()
    }

    private fun checkPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED) {
            // Permission granted, get location
            getCurrentLocation()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                1
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        if (requestCode == 1 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // Permission granted, get location
            getCurrentLocation()
        } else {
            Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private fun getCurrentLocation() {
        fusedLocationClient.lastLocation.addOnSuccessListener(this, OnSuccessListener<Location> { location ->
            if (location != null) {
                val latitude = location.latitude
                val longitude = location.longitude
                Log.d("CurrentLocation", "Latitude: $latitude, Longitude: $longitude")
                Toast.makeText(this, "Latitude: $latitude, Longitude: $longitude", Toast.LENGTH_LONG).show()

                // Fetch nearby places based on location
                fetchNearbyPlaces(latitude, longitude)
            } else {
                Log.d("CurrentLocation", "Location is null")
                Toast.makeText(this, "Location is not available", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun fetchNearbyPlaces(latitude: Double, longitude: Double) {
        val location = "$latitude,$longitude"
        // Use your repository to get nearby places (API call)
        val viewModel = PlacesRetrievalViewModel()
        viewModel.fetchLocations(location)?.observe(this, { result ->
            when (result.status) {
                Result.Status.SUCCESS -> {
                    // Handle the list of places
                    Toast.makeText(this, "Found places: ${result.data?.response?.groups?.get(0)?.items?.size}", Toast.LENGTH_SHORT).show()
                }
                Result.Status.ERROR -> {
                    // Handle error
                    Toast.makeText(this, "Error fetching nearby places", Toast.LENGTH_SHORT).show()
                }
                Result.Status.LOADING -> {
                    // Show loading state
                }
            }
        })
    }

}


/*
Result.Status.SUCCESS: Since Status is an enum class nested inside the Result class, you need to reference
it as Result.Status.SUCCESS, Result.Status.ERROR, and Result.Status.LOADING.

The result.status is an instance of the Status enum, so you should use the fully qualified name
Result.Status.*.
 */
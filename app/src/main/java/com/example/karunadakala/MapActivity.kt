package com.example.karunadakala

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // 📍 Locations
        val bengaluru = LatLng(12.9716, 77.5946)
        val mysore = LatLng(12.2958, 76.6394)
        val udupi = LatLng(13.3409, 74.7421)

        // 🎭 EVENT MARKERS (RED)
        mMap.addMarker(
            MarkerOptions()
                .position(bengaluru)
                .title("Bharatanatyam Event - Bengaluru")
                .snippet("Date: 12 May | Traditional Dance Event")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
        )

        mMap.addMarker(
            MarkerOptions()
                .position(mysore)
                .title("Dollu Kunitha Festival - Mysore")
                .snippet("Date: 15 May | Folk Performance")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
        )

        // 🛠 WORKSHOP MARKER (BLUE)
        mMap.addMarker(
            MarkerOptions()
                .position(udupi)
                .title("Yakshagana Workshop - Udupi")
                .snippet("Learn traditional Yakshagana art")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE))
        )

        // 👇 CLICK FEATURE (IMPORTANT UPGRADE)
        mMap.setOnMarkerClickListener { marker ->
            marker.showInfoWindow()
            true
        }

        // 🗺 Move camera to Karnataka
        mMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(bengaluru, 6f)
        )
    }
}
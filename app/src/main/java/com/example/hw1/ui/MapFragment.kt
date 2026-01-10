package com.example.hw1.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.hw1.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapFragment : Fragment(R.layout.fragment_map) {

    private var googleMap: GoogleMap? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFrag = childFragmentManager
            .findFragmentById(R.id.map) as? SupportMapFragment

        mapFrag?.getMapAsync { map ->
            googleMap = map
        }
    }

    fun zoom(lat: Double, lon: Double) {
        val map = googleMap ?: return
        val pos = LatLng(lat, lon)
        map.animateCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f))
        map.addMarker(
            MarkerOptions()
                .position(pos)
                .title("Score location")
        )?.showInfoWindow()
    }
}

